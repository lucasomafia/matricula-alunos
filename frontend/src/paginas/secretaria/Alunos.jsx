import { useEffect, useState } from 'react'
import { api } from '../../api.js'

const VAZIO = { id: null, nome: '', login: '', senha: '', matricula: '', cursoId: '' }

export default function Alunos() {
  const [alunos, setAlunos] = useState([])
  const [cursos, setCursos] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')

  async function carregar() {
    setAlunos(await api('GET', '/alunos'))
    setCursos(await api('GET', '/cursos'))
  }

  useEffect(() => { carregar() }, [])

  const nomeCurso = (id) => cursos.find((c) => c.id === id)?.nome || '-'

  async function salvar(evento) {
    evento.preventDefault()
    setErro('')
    try {
      if (form.id) await api('PUT', '/alunos/' + form.id, form)
      else await api('POST', '/alunos', form)
      setForm(VAZIO)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  async function excluir(id) {
    setErro('')
    try {
      await api('DELETE', '/alunos/' + id)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  const campo = (nome) => ({ value: form[nome] ?? '', onChange: (e) => setForm({ ...form, [nome]: e.target.value }) })

  return (
    <div>
      <h2>Alunos</h2>
      <form onSubmit={salvar}>
        Nome: <input {...campo('nome')} required />
        Matrícula: <input {...campo('matricula')} required size={10} />
        Curso:{' '}
        <select {...campo('cursoId')} required>
          <option value="">Selecione</option>
          {cursos.map((c) => <option key={c.id} value={c.id}>{c.nome}</option>)}
        </select>
        <br />
        Login: <input {...campo('login')} required />
        Senha: <input type="password" {...campo('senha')} required={!form.id} placeholder={form.id ? 'manter atual' : ''} />
        <button type="submit">{form.id ? 'Salvar alteração' : 'Cadastrar'}</button>
        {form.id && <button type="button" className="secundario" onClick={() => setForm(VAZIO)}>Cancelar edição</button>}
      </form>
      {erro && <p className="erro">{erro}</p>}
      <table>
        <thead><tr><th>Matrícula</th><th>Nome</th><th>Login</th><th>Curso</th><th>Ações</th></tr></thead>
        <tbody>
          {alunos.map((a) => (
            <tr key={a.id}>
              <td>{a.matricula}</td>
              <td>{a.nome}</td>
              <td>{a.login}</td>
              <td>{nomeCurso(a.cursoId)}</td>
              <td>
                <button className="secundario" onClick={() => setForm({ ...a, senha: '' })}>Editar</button>
                <button className="perigo" onClick={() => excluir(a.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
