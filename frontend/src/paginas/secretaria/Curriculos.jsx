import { useEffect, useState } from 'react'
import { api } from '../../api.js'

const VAZIO = { id: null, semestre: '', inicio: '', fim: '', disciplinaIds: [] }

export default function Curriculos() {
  const [curriculos, setCurriculos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')

  async function carregar() {
    setCurriculos(await api('GET', '/curriculos'))
    setDisciplinas(await api('GET', '/disciplinas'))
  }

  useEffect(() => { carregar() }, [])

  const nomeDisciplina = (id) => disciplinas.find((d) => d.id === id)?.nome || id

  function marcarDisciplina(id) {
    const marcadas = form.disciplinaIds.includes(id)
      ? form.disciplinaIds.filter((d) => d !== id)
      : [...form.disciplinaIds, id]
    setForm({ ...form, disciplinaIds: marcadas })
  }

  function editar(curriculo) {
    setForm({
      id: curriculo.id,
      semestre: curriculo.semestre,
      inicio: curriculo.periodoMatricula.inicio,
      fim: curriculo.periodoMatricula.fim,
      disciplinaIds: curriculo.ofertas.map((o) => o.disciplinaId),
    })
  }

  async function executar(acao) {
    setErro('')
    try {
      await acao()
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  function salvar(evento) {
    evento.preventDefault()
    executar(async () => {
      if (form.id) await api('PUT', '/curriculos/' + form.id, form)
      else await api('POST', '/curriculos', form)
      setForm(VAZIO)
    })
  }

  return (
    <div>
      <h2>Gerar currículo do semestre</h2>
      <form onSubmit={salvar}>
        Semestre: <input value={form.semestre} onChange={(e) => setForm({ ...form, semestre: e.target.value })} placeholder="2027/1" required />
        Período de matrículas: de <input type="date" value={form.inicio} onChange={(e) => setForm({ ...form, inicio: e.target.value })} required />
        até <input type="date" value={form.fim} onChange={(e) => setForm({ ...form, fim: e.target.value })} required />
        <p>Disciplinas oferecidas:</p>
        {disciplinas.map((d) => (
          <div key={d.id}>
            <label>
              <input type="checkbox" checked={form.disciplinaIds.includes(d.id)} onChange={() => marcarDisciplina(d.id)} />
              {d.codigo} - {d.nome}
            </label>
          </div>
        ))}
        <button type="submit">{form.id ? 'Salvar alteração' : 'Gerar currículo'}</button>
        {form.id && <button type="button" className="secundario" onClick={() => setForm(VAZIO)}>Cancelar edição</button>}
      </form>
      {erro && <p className="erro">{erro}</p>}

      <h2>Currículos</h2>
      {curriculos.map((c) => (
        <div key={c.id}>
          <h3>
            {c.semestre} <span className={'selo selo-' + c.status}>{c.status}</span>{' '}
            <span className="info">matrículas de {c.periodoMatricula.inicio} a {c.periodoMatricula.fim}</span>
          </h3>
          {c.status === 'EM_PREPARACAO' && (
            <>
              <button className="secundario" onClick={() => editar(c)}>Editar</button>
              <button onClick={() => executar(() => api('POST', `/curriculos/${c.id}/abrir`))}>Abrir período de matrículas</button>
            </>
          )}
          {c.status === 'MATRICULAS_ABERTAS' && (
            <button className="perigo" onClick={() => executar(() => api('POST', `/curriculos/${c.id}/encerrar`))}>Encerrar período de matrículas</button>
          )}
          <table>
            <thead><tr><th>Disciplina</th><th>Inscritos</th><th>Situação</th></tr></thead>
            <tbody>
              {c.ofertas.map((o) => (
                <tr key={o.disciplinaId}>
                  <td>{nomeDisciplina(o.disciplinaId)}</td>
                  <td>{o.inscritos} / 60</td>
                  <td><span className={'selo selo-' + o.status}>{o.status}</span></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      ))}
    </div>
  )
}
