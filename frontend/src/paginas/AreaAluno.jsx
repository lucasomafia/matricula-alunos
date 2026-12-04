import { useEffect, useState } from 'react'
import { api } from '../api.js'

export default function AreaAluno() {
  const [curriculos, setCurriculos] = useState([])
  const [curriculoId, setCurriculoId] = useState('')
  const [disciplinas, setDisciplinas] = useState([])
  const [matriculas, setMatriculas] = useState([])
  const [cobranca, setCobranca] = useState(null)
  const [erro, setErro] = useState('')
  const [mensagem, setMensagem] = useState('')

  const curriculo = curriculos.find((c) => c.id === curriculoId)
  const periodoAberto = curriculo?.status === 'MATRICULAS_ABERTAS'

  async function carregarInicio() {
    const lista = await api('GET', '/curriculos')
    setCurriculos(lista)
    setDisciplinas(await api('GET', '/disciplinas'))
    const aberto = lista.find((c) => c.status === 'MATRICULAS_ABERTAS') || lista[0]
    if (aberto && !curriculoId) setCurriculoId(aberto.id)
  }

  async function carregarMatriculas() {
    if (!curriculoId) return
    setCurriculos(await api('GET', '/curriculos'))
    setMatriculas(await api('GET', '/aluno/matriculas?curriculoId=' + curriculoId))
    setCobranca(await api('GET', '/aluno/cobranca?curriculoId=' + curriculoId))
  }

  useEffect(() => { carregarInicio() }, [])
  useEffect(() => { carregarMatriculas() }, [curriculoId])

  const disciplina = (id) => disciplinas.find((d) => d.id === id) || { nome: id, valor: 0 }
  const quantidade = (tipo) => matriculas.filter((m) => m.tipo === tipo).length

  async function executar(acao, textoSucesso) {
    setErro('')
    setMensagem('')
    try {
      await acao()
      setMensagem(textoSucesso)
      carregarMatriculas()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  const matricular = (disciplinaId, tipo) =>
    executar(() => api('POST', '/aluno/matriculas', { disciplinaId, tipo }),
      'Matrícula realizada. O sistema de cobranças foi notificado.')

  const cancelar = (id) =>
    executar(() => api('DELETE', '/aluno/matriculas/' + id),
      'Matrícula cancelada. O sistema de cobranças foi notificado.')

  if (curriculos.length === 0) return <p>Nenhum currículo cadastrado ainda.</p>

  return (
    <div>
      Semestre:{' '}
      <select value={curriculoId} onChange={(e) => setCurriculoId(e.target.value)}>
        {curriculos.map((c) => <option key={c.id} value={c.id}>{c.semestre} ({c.status})</option>)}
      </select>
      {curriculo && (
        <p className="info">Período de matrículas: {curriculo.periodoMatricula.inicio} a {curriculo.periodoMatricula.fim}</p>
      )}
      {erro && <p className="erro">{erro}</p>}
      {mensagem && <p className="sucesso">{mensagem}</p>}

      <h2>Minhas matrículas</h2>
      <p>Obrigatórias: {quantidade('OBRIGATORIA')} / 4 — Optativas: {quantidade('OPTATIVA')} / 2</p>
      <table>
        <thead><tr><th>Disciplina</th><th>Tipo</th><th>Valor</th><th>Ações</th></tr></thead>
        <tbody>
          {matriculas.map((m) => (
            <tr key={m.id}>
              <td>{disciplina(m.disciplinaId).nome}</td>
              <td>{m.tipo}</td>
              <td>R$ {disciplina(m.disciplinaId).valor.toFixed(2)}</td>
              <td>{periodoAberto && <button className="perigo" onClick={() => cancelar(m.id)}>Cancelar</button>}</td>
            </tr>
          ))}
        </tbody>
      </table>
      <p>Valor do semestre enviado ao sistema de cobranças: R$ {(cobranca?.valorTotal || 0).toFixed(2)}</p>

      <h2>Disciplinas oferecidas</h2>
      <table>
        <thead><tr><th>Código</th><th>Disciplina</th><th>Créditos</th><th>Valor</th><th>Inscritos</th><th>Situação</th><th>Matricular</th></tr></thead>
        <tbody>
          {curriculo?.ofertas.map((o) => {
            const d = disciplina(o.disciplinaId)
            const jaMatriculado = matriculas.some((m) => m.disciplinaId === o.disciplinaId)
            const podeMatricular = periodoAberto && o.status === 'ABERTA' && !jaMatriculado
            return (
              <tr key={o.disciplinaId}>
                <td>{d.codigo}</td>
                <td>{d.nome}</td>
                <td>{d.creditos}</td>
                <td>R$ {d.valor.toFixed(2)}</td>
                <td>{o.inscritos} / 60</td>
                <td><span className={'selo selo-' + o.status}>{o.status}</span></td>
                <td>
                  {jaMatriculado && <span className="selo selo-ATIVA">Matriculado</span>}
                  {podeMatricular && (
                    <>
                      <button onClick={() => matricular(o.disciplinaId, 'OBRIGATORIA')}>Obrigatória</button>
                      <button className="secundario" onClick={() => matricular(o.disciplinaId, 'OPTATIVA')}>Optativa</button>
                    </>
                  )}
                </td>
              </tr>
            )
          })}
        </tbody>
      </table>
    </div>
  )
}
