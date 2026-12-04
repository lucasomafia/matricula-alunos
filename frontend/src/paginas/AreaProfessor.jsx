import { useEffect, useState } from 'react'
import { api } from '../api.js'

export default function AreaProfessor() {
  const [curriculos, setCurriculos] = useState([])
  const [curriculoId, setCurriculoId] = useState('')
  const [disciplinas, setDisciplinas] = useState([])
  const [selecionada, setSelecionada] = useState(null)
  const [alunos, setAlunos] = useState([])
  const [erro, setErro] = useState('')

  useEffect(() => {
    api('GET', '/curriculos').then((lista) => {
      setCurriculos(lista)
      if (lista.length > 0) setCurriculoId(lista[0].id)
    })
    api('GET', '/professor/disciplinas').then(setDisciplinas)
  }, [])

  useEffect(() => {
    if (!selecionada || !curriculoId) return
    setErro('')
    api('GET', `/professor/disciplinas/${selecionada.id}/alunos?curriculoId=${curriculoId}`)
      .then(setAlunos)
      .catch((falha) => setErro(falha.message))
  }, [selecionada, curriculoId])

  const curriculo = curriculos.find((c) => c.id === curriculoId)
  const oferta = (disciplinaId) => curriculo?.ofertas.find((o) => o.disciplinaId === disciplinaId)

  return (
    <div>
      Semestre:{' '}
      <select value={curriculoId} onChange={(e) => setCurriculoId(e.target.value)}>
        {curriculos.map((c) => <option key={c.id} value={c.id}>{c.semestre} ({c.status})</option>)}
      </select>

      <h2>Minhas disciplinas</h2>
      <table>
        <thead><tr><th>Código</th><th>Disciplina</th><th>Inscritos</th><th>Situação</th><th></th></tr></thead>
        <tbody>
          {disciplinas.map((d) => (
            <tr key={d.id}>
              <td>{d.codigo}</td>
              <td>{d.nome}</td>
              <td>{oferta(d.id) ? oferta(d.id).inscritos : '-'}</td>
              <td>{oferta(d.id) ? <span className={'selo selo-' + oferta(d.id).status}>{oferta(d.id).status}</span> : 'Não oferecida neste semestre'}</td>
              <td><button className="secundario" onClick={() => setSelecionada(d)}>Ver alunos</button></td>
            </tr>
          ))}
        </tbody>
      </table>

      {erro && <p className="erro">{erro}</p>}
      {selecionada && (
        <div>
          <h2>Alunos matriculados em {selecionada.nome}</h2>
          {alunos.length === 0 ? <p>Nenhum aluno matriculado.</p> : (
            <table>
              <thead><tr><th>Matrícula</th><th>Nome</th></tr></thead>
              <tbody>
                {alunos.map((a) => <tr key={a.id}><td>{a.matricula}</td><td>{a.nome}</td></tr>)}
              </tbody>
            </table>
          )}
        </div>
      )}
    </div>
  )
}
