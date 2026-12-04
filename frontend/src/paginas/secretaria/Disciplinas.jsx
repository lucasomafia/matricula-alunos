import { useEffect, useState } from 'react'
import { api } from '../../api.js'

const VAZIO = { id: null, codigo: '', nome: '', creditos: '', valor: '', cursoId: '', professorId: '' }

export default function Disciplinas() {
  const [disciplinas, setDisciplinas] = useState([])
  const [cursos, setCursos] = useState([])
  const [professores, setProfessores] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')

  async function carregar() {
    setDisciplinas(await api('GET', '/disciplinas'))
    setCursos(await api('GET', '/cursos'))
    setProfessores(await api('GET', '/professores'))
  }

  useEffect(() => { carregar() }, [])

  const nomeCurso = (id) => cursos.find((c) => c.id === id)?.nome || '-'
  const nomeProfessor = (id) => professores.find((p) => p.id === id)?.nome || '-'

  async function salvar(evento) {
    evento.preventDefault()
    setErro('')
    try {
      const corpo = { ...form, creditos: Number(form.creditos), valor: Number(form.valor) }
      if (form.id) await api('PUT', '/disciplinas/' + form.id, corpo)
      else await api('POST', '/disciplinas', corpo)
      setForm(VAZIO)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  async function excluir(id) {
    setErro('')
    try {
      await api('DELETE', '/disciplinas/' + id)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  const campo = (nome) => ({ value: form[nome] ?? '', onChange: (e) => setForm({ ...form, [nome]: e.target.value }) })

  return (
    <div>
      <h2>Disciplinas</h2>
      <form onSubmit={salvar}>
        Código: <input {...campo('codigo')} required size={6} />
        Nome: <input {...campo('nome')} required />
        Créditos: <input type="number" {...campo('creditos')} required style={{ width: 60 }} />
        Valor (R$): <input type="number" step="0.01" {...campo('valor')} required style={{ width: 80 }} />
        <br />
        Curso:{' '}
        <select {...campo('cursoId')} required>
          <option value="">Selecione</option>
          {cursos.map((c) => <option key={c.id} value={c.id}>{c.nome}</option>)}
        </select>
        Professor:{' '}
        <select {...campo('professorId')}>
          <option value="">Sem professor</option>
          {professores.map((p) => <option key={p.id} value={p.id}>{p.nome}</option>)}
        </select>
        <button type="submit">{form.id ? 'Salvar alteração' : 'Cadastrar'}</button>
        {form.id && <button type="button" className="secundario" onClick={() => setForm(VAZIO)}>Cancelar edição</button>}
      </form>
      {erro && <p className="erro">{erro}</p>}
      <table>
        <thead><tr><th>Código</th><th>Nome</th><th>Créditos</th><th>Valor</th><th>Curso</th><th>Professor</th><th>Ações</th></tr></thead>
        <tbody>
          {disciplinas.map((d) => (
            <tr key={d.id}>
              <td>{d.codigo}</td>
              <td>{d.nome}</td>
              <td>{d.creditos}</td>
              <td>R$ {d.valor.toFixed(2)}</td>
              <td>{nomeCurso(d.cursoId)}</td>
              <td>{nomeProfessor(d.professorId)}</td>
              <td>
                <button className="secundario" onClick={() => setForm(d)}>Editar</button>
                <button className="perigo" onClick={() => excluir(d.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
