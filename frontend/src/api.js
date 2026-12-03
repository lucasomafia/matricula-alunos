const URL_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

export function sessaoSalva() {
  const texto = localStorage.getItem('sessao')
  return texto ? JSON.parse(texto) : null
}

export function salvarSessao(sessao) {
  if (sessao) localStorage.setItem('sessao', JSON.stringify(sessao))
  else localStorage.removeItem('sessao')
}

export async function api(metodo, caminho, corpo) {
  const sessao = sessaoSalva()
  const resposta = await fetch(URL_BASE + caminho, {
    method: metodo,
    headers: {
      'Content-Type': 'application/json',
      ...(sessao ? { Authorization: 'Bearer ' + sessao.token } : {}),
    },
    body: corpo ? JSON.stringify(corpo) : undefined,
  })
  if (resposta.status === 401 && sessao) {
    salvarSessao(null)
    window.location.reload()
  }
  if (resposta.status === 404 && metodo === 'GET') return null
  const texto = await resposta.text()
  const dados = texto ? JSON.parse(texto) : null
  if (!resposta.ok) throw new Error(dados?.mensagem || 'Erro ' + resposta.status)
  return dados
}
