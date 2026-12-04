import { useEffect, useState } from 'react'
import { api } from '../../api.js'

const VAZIO = { id: null, nome: '', creditos: '' }

export default function Cursos() {
  const [cursos, setCursos] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')

  async function carregar() {
    setCursos(await api('GET', '/cursos'))
  }

  useEffect(() => { carregar() }, [])

  async function salvar(evento) {
    evento.preventDefault()
    setErro('')
    try {
      const corpo = { nome: form.nome, creditos: Number(form.creditos) }
      if (form.id) await api('PUT', '/cursos/' + form.id, corpo)
      else await api('POST', '/cursos', corpo)
      setForm(VAZIO)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  async function excluir(id) {
    setErro('')
    try {
      await api('DELETE', '/cursos/' + id)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  return (
    <div>
      <h2>Cursos</h2>
      <form onSubmit={salvar}>
        Nome: <input value={form.nome} onChange={(e) => setForm({ ...form, nome: e.target.value })} required />
        Créditos: <input type="number" value={form.creditos} onChange={(e) => setForm({ ...form, creditos: e.target.value })} required />
        <button type="submit">{form.id ? 'Salvar alteração' : 'Cadastrar'}</button>
        {form.id && <button type="button" className="secundario" onClick={() => setForm(VAZIO)}>Cancelar edição</button>}
      </form>
      {erro && <p className="erro">{erro}</p>}
      <table>
        <thead><tr><th>Nome</th><th>Créditos</th><th>Ações</th></tr></thead>
        <tbody>
          {cursos.map((curso) => (
            <tr key={curso.id}>
              <td>{curso.nome}</td>
              <td>{curso.creditos}</td>
              <td>
                <button className="secundario" onClick={() => setForm(curso)}>Editar</button>
                <button className="perigo" onClick={() => excluir(curso.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
