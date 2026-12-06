import { useEffect, useState } from "react";
import { api } from "../api.js";

function Cartao({ d, aoAvaliar }) {
  const [parecer, setParecer] = useState("APROVADO");
  const [obs, setObs] = useState("");
  const { pedido: p, cliente: c, automovel: a } = d;
  const vinculos = c?.vinculosEmpregaticios || [];
  const total = vinculos.reduce((soma, v) => soma + Number(v.rendimento || 0), 0);

  return (
    <div style={{ border: "1px solid #ccc", padding: 12, margin: "12px 0" }}>
      <p>
        <b>Cliente:</b> {c?.nome} (CPF {c?.cpf}) — {c?.profissao}<br />
        <b>Automóvel:</b> {a ? `${a.marca} ${a.modelo} ${a.ano} (${a.placa})` : "—"}<br />
        <b>Período:</b> {p.dataInicio} a {p.dataFim}
      </p>
      <b>Rendimentos</b>
      {vinculos.map((v, i) => <div key={i}>{v.entidadeEmpregadora}: R$ {Number(v.rendimento).toFixed(2)}</div>)}
      <div><b>Total: R$ {total.toFixed(2)}</b></div>
      <br />
      <select value={parecer} onChange={(e) => setParecer(e.target.value)}>
        <option value="APROVADO">Aprovar</option>
        <option value="REPROVADO">Reprovar</option>
      </select>
      <input placeholder="Justificativa" value={obs} onChange={(e) => setObs(e.target.value)} />
      <button onClick={() => aoAvaliar(p.id, parecer, obs)}>Registrar avaliação</button>
    </div>
  );
}

export default function Avaliacoes() {
  const [lista, setLista] = useState([]);
  const [msg, setMsg] = useState("");

  const carregar = () => api("/pedidos/pendentes").then(setLista).catch((e) => setMsg(e.message));
  useEffect(() => { carregar(); }, []);

  async function avaliar(id, parecer, observacao) {
    try {
      await api(`/pedidos/${id}/avaliacao`, "POST", { parecer, observacao });
      setMsg("Avaliação registrada.");
      carregar();
    } catch (err) { setMsg(err.message); }
  }

  return (
    <>
      <h1>Pedidos pendentes</h1>
      {msg && <p className="msg">{msg}</p>}
      {lista.length === 0 && <p>Nenhum pedido aguardando avaliação.</p>}
      {lista.map((d) => <Cartao key={d.pedido.id} d={d} aoAvaliar={avaliar} />)}
    </>
  );
}