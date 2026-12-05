export async function api(caminho, method = "GET", dados) {
  const resposta = await fetch("/api" + caminho, {
    method,
    headers: { "Content-Type": "application/json" },
    body: dados ? JSON.stringify(dados) : undefined
  });
  const texto = await resposta.text();
  if (!resposta.ok) throw new Error(texto || "Erro " + resposta.status);
  return texto ? JSON.parse(texto) : null;
}