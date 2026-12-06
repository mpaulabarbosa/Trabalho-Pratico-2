import { useEffect, useState } from "react";
import { api } from "../api.js";
import Status from "../components/Status.jsx";

const situacoes = ["CONCEDIDO", "EM_PAGAMENTO", "QUITADO", "CANCELADO"];

function Cartao({ d, agente, recarregar, setMsg }) {
  const { pedido: p, cliente: c, automovel: a, contrato: ct } = d;
  const [valor, setValor] = useState("");
  const [prazo, setPrazo] = useState("");
  const banco = agente.tipo === "BANCO";

  async function executar(chamada, texto) {
    try {
      await chamada();
      setMsg(texto);
      recarregar();
    } catch (err) { setMsg(err.message); }
  }

  const conceder = (e) => {
    e.preventDefault();
    executar(() => api("/contratos", "POST",
      { pedidoId: p.id, valorFinanciado: Number(valor), prazoMeses: Number(prazo) }), "Contrato de crédito criado.");
  };

  return (
    <div className="card">
      <p>
        <Status valor={p.status} /><br />
        <b>Cliente:</b> {c?.nome} (CPF {c?.cpf})<br />
        <b>Automóvel:</b> {a ? `${a.marca} ${a.modelo} (${a.placa})` : "—"}<br />
        <b>Período:</b> {p.dataInicio} a {p.dataFim}
      </p>

      {ct ? (
        <p>
          <b>Crédito:</b> R$ {Number(ct.valorFinanciado).toFixed(2)} em {ct.prazoMeses} meses — {ct.situacao}
          {ct.bancoId === agente.id && (
            <> <select value={ct.situacao}
              onChange={(e) => executar(() => api(`/contratos/${ct.id}/situacao`, "PUT", { situacao: e.target.value }),
                "Situação do crédito atualizada.")}>
              {situacoes.map((s) => <option key={s} value={s}>{s}</option>)}
            </select></>
          )}
        </p>
      ) : (
        banco && p.status === "APROVADO" && (
          <form onSubmit={conceder}>
            <b>Conceder crédito</b><br />
            <input type="number" min="1" step="0.01" required placeholder="Valor financiado"
              value={valor} onChange={(e) => setValor(e.target.value)} />
            <input type="number" min="1" required placeholder="Prazo (meses)"
              value={prazo} onChange={(e) => setPrazo(e.target.value)} />
            <button type="submit">Criar contrato</button>
          </form>
        )
      )}

      {p.status === "APROVADO" && p.agenteId === agente.id && (
        <button onClick={() => executar(() => api(`/pedidos/${p.id}/executar`, "PUT"), "Pedido em execução.")}>
          Colocar em execução
        </button>
      )}
    </div>
  );
}

export default function Contratos({ agente }) {
  const [lista, setLista] = useState([]);
  const [msg, setMsg] = useState("");

  const carregar = () => api("/pedidos/aprovados").then(setLista).catch((e) => setMsg(e.message));
  useEffect(() => { carregar(); }, []);

  return (
    <>
      <h1>Pedidos aprovados e contratos</h1>
      {msg && <p className="msg">{msg}</p>}
      {lista.length === 0 && <p>Nenhum pedido aprovado.</p>}
      {lista.map((d) => <Cartao key={d.pedido.id} d={d} agente={agente} recarregar={carregar} setMsg={setMsg} />)}
    </>
  );
}