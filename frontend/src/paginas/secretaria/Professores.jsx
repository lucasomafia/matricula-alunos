import { useEffect, useState } from 'react'
import { api } from '../../api.js'

const VAZIO = { id: null, nome: '', login: '', senha: '' }

export default function Professores() {
  const [professores, setProfessores] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [erro, setErro] = useState('')

  async function carregar() {
    setProfessores(await api('GET', '/professores'))
  }

  useEffect(() => { carregar() }, [])

  async function salvar(evento) {
    evento.preventDefault()
    setErro('')
    try {
      if (form.id) await api('PUT', '/professores/' + form.id, form)
      else await api('POST', '/professores', form)
      setForm(VAZIO)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  async function excluir(id) {
    setErro('')
    try {
      await api('DELETE', '/professores/' + id)
      carregar()
    } catch (falha) {
      setErro(falha.message)
    }
  }

  const campo = (nome) => ({ value: form[nome] ?? '', onChange: (e) => setForm({ ...form, [nome]: e.target.value }) })

  return (
    <div>
      <h2>Professores</h2>
      <form onSubmit={salvar}>
        Nome: <input {...campo('nome')} required />
        Login: <input {...campo('login')} required />
        Senha: <input type="password" {...campo('senha')} required={!form.id} placeholder={form.id ? 'manter atual' : ''} />
        <button type="submit">{form.id ? 'Salvar alteração' : 'Cadastrar'}</button>
        {form.id && <button type="button" className="secundario" onClick={() => setForm(VAZIO)}>Cancelar edição</button>}
      </form>
      {erro && <p className="erro">{erro}</p>}
      <table>
        <thead><tr><th>Nome</th><th>Login</th><th>Ações</th></tr></thead>
        <tbody>
          {professores.map((p) => (
            <tr key={p.id}>
              <td>{p.nome}</td>
              <td>{p.login}</td>
              <td>
                <button className="secundario" onClick={() => setForm({ ...p, senha: '' })}>Editar</button>
                <button className="perigo" onClick={() => excluir(p.id)}>Excluir</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
