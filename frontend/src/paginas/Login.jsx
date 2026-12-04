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
    <div className="pagina-login">
      <div className="cartao-login">
        <h1>Sistema de Matrículas</h1>
        <p>Entre com seu usuário e senha</p>
        <form onSubmit={enviar}>
          <label>
            Usuário
            <input value={login} onChange={(e) => setLogin(e.target.value)} required />
          </label>
          <label>
            Senha
            <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} required />
          </label>
          <button type="submit">Entrar</button>
        </form>
        {erro && <p className="erro">{erro}</p>}
      </div>
    </div>
  )
}
