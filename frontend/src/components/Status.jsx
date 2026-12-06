const nomes = {
  EM_ANALISE: "Em análise", APROVADO: "Aprovado", REPROVADO: "Reprovado",
  CANCELADO: "Cancelado", EM_EXECUCAO: "Contrato em execução"
};

export default function Status({ valor }) {
  return <span className={`badge ${valor}`}>{nomes[valor] || valor}</span>;
}