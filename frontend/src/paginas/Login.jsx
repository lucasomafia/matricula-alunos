import { useState } from 'react'
import { api } from '../api.js'

export default function Login({ aoEntrar }) {
  const [login, setLogin] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')

  async function enviar(evento) {
    evento.preventDefault()
    setErro('')
    try {
      aoEntrar(await api('POST', '/auth/login', { login, senha }))
    } catch (falha) {
      setErro(falha.message)
    }
  }

  return (
    <div>
      <h1>Sistema de Matrículas</h1>
      <h2>Login</h2>
      <form onSubmit={enviar}>
        <div>
          Usuário: <input value={login} onChange={(e) => setLogin(e.target.value)} required />
        </div>
        <div>
          Senha: <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} required />
        </div>
        <button type="submit">Entrar</button>
      </form>
      {erro && <p className="erro">{erro}</p>}
    </div>
  )
}
