import { useState } from 'react'
import { salvarSessao, sessaoSalva } from './api.js'
import Login from './paginas/Login.jsx'
import Secretaria from './paginas/Secretaria.jsx'
import AreaAluno from './paginas/AreaAluno.jsx'
import AreaProfessor from './paginas/AreaProfessor.jsx'

export default function App() {
  const [sessao, setSessao] = useState(sessaoSalva())

  function entrar(dados) {
    salvarSessao(dados)
    setSessao(dados)
  }

  function sair() {
    salvarSessao(null)
    setSessao(null)
  }

  if (!sessao) return <Login aoEntrar={entrar} />

  return (
    <div>
      <h1>Sistema de Matrículas</h1>
      <p>
        {sessao.nome} ({sessao.perfil}) <button onClick={sair}>Sair</button>
      </p>
      <hr />
      {sessao.perfil === 'SECRETARIA' && <Secretaria />}
      {sessao.perfil === 'ALUNO' && <AreaAluno />}
      {sessao.perfil === 'PROFESSOR' && <AreaProfessor />}
    </div>
  )
}
