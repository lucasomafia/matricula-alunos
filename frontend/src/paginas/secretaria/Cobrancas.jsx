import { useEffect, useState } from 'react'
import { api } from '../../api.js'

export default function Cobrancas() {
  const [notificacoes, setNotificacoes] = useState([])

  useEffect(() => {
    api('GET', '/cobrancas').then(setNotificacoes)
  }, [])

  return (
    <div>
      <h2>Notificações enviadas ao sistema de cobranças</h2>
      <table>
        <thead><tr><th>Data/hora</th><th>Aluno</th><th>Semestre</th><th>Disciplinas</th><th>Valor total</th></tr></thead>
        <tbody>
          {notificacoes.map((n) => (
            <tr key={n.id}>
              <td>{new Date(n.dataHora).toLocaleString('pt-BR')}</td>
              <td>{n.nomeAluno}</td>
              <td>{n.semestre}</td>
              <td>{n.itens.map((i) => i.nomeDisciplina).join(', ') || '-'}</td>
              <td>R$ {n.valorTotal.toFixed(2)}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
