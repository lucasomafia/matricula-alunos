import { useState } from 'react'
import Cursos from './secretaria/Cursos.jsx'
import Disciplinas from './secretaria/Disciplinas.jsx'
import Professores from './secretaria/Professores.jsx'
import Alunos from './secretaria/Alunos.jsx'
import Curriculos from './secretaria/Curriculos.jsx'
import Cobrancas from './secretaria/Cobrancas.jsx'

const ABAS = {
  Cursos,
  Disciplinas,
  Professores,
  Alunos,
  'Currículos e Períodos': Curriculos,
  'Cobranças': Cobrancas,
}

export default function Secretaria() {
  const [aba, setAba] = useState('Cursos')
  const Pagina = ABAS[aba]
  return (
    <div>
      <div className="abas">
        {Object.keys(ABAS).map((nome) => (
          <button key={nome} onClick={() => setAba(nome)} className={nome === aba ? 'ativa' : ''}>
            {nome}
          </button>
        ))}
      </div>
      <Pagina />
    </div>
  )
}
