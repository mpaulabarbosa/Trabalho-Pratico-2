import { useEffect, useState } from "react";
import { api } from "../api.js";
import Status from "../components/Status.jsx";

const vazio = { automovelId: "", dataInicio: "", dataFim: "" };

export default function PedidosCliente() {
  const [pedidos, setPedidos] = useState([]);
  const [carros, setCarros] = useState([]);
  const [form, setForm] = useState(vazio);
  const [editando, setEditando] = useState(null);
  const [msg, setMsg] = useState("");

  const carregar = () => api("/pedidos/meus").then(setPedidos).catch((e) => setMsg(e.message));
  useEffect(() => {
    carregar();
    api("/automoveis").then(setCarros).catch((e) => setMsg(e.message));
  }, []);

  async function salvar(e) {
    e.preventDefault();
    try {
      await api(editando ? `/pedidos/${editando}` : "/pedidos", editando ? "PUT" : "POST", form);
      setMsg(editando ? "Pedido atualizado." : "Pedido criado.");
      setForm(vazio);
      setEditando(null);
      carregar();
    } catch (err) { setMsg(err.message); }
  }

  async function cancelar(id) {
    if (!window.confirm("Cancelar este pedido?")) return;
    try {
      await api(`/pedidos/${id}/cancelar`, "PUT");
      setMsg("Pedido cancelado.");
      carregar();
    } catch (err) { setMsg(err.message); }
  }

  function editar(p) {
    setEditando(p.id);
    setForm({ automovelId: p.automovelId, dataInicio: p.dataInicio, dataFim: p.dataFim });
    window.scrollTo(0, 0);
  }

  return (
    <>
      <h1>Meus pedidos</h1>
      {msg && <p className="msg">{msg}</p>}

      <form onSubmit={salvar}>
        <h2>{editando ? "Editar pedido" : "Novo pedido de aluguel"}</h2>
        <select required value={form.automovelId} onChange={(e) => setForm({ ...form, automovelId: e.target.value })}>
          <option value="">Escolha o automóvel</option>
          {carros.filter((c) => !c.meu).map((c) => <option key={c.id} value={c.id}>{c.marca} {c.modelo} {c.ano} ({c.placa})</option>)}
        </select>
        <label> Início: <input type="date" required value={form.dataInicio}
          onChange={(e) => setForm({ ...form, dataInicio: e.target.value })} /></label>
        <label> Fim: <input type="date" required value={form.dataFim}
          onChange={(e) => setForm({ ...form, dataFim: e.target.value })} /></label>
        <button type="submit">{editando ? "Salvar edição" : "Criar pedido"}</button>
        {editando && <button type="button" onClick={() => { setEditando(null); setForm(vazio); }}>Cancelar edição</button>}
      </form>

      <table>
        <thead><tr><th>Automóvel</th><th>Período</th><th>Criado em</th><th>Status</th><th>Avaliação</th><th>Crédito</th><th>Ações</th></tr></thead>
        <tbody>
          {pedidos.map(({ pedido: p, automovel: a, avaliacao: av, contrato: ct }) => (
            <tr key={p.id}>
              <td>{a ? `${a.marca} ${a.modelo} (${a.placa})` : "—"}</td>
              <td>{p.dataInicio} a {p.dataFim}</td>
              <td>{p.dataCriacao.replace("T", " ").slice(0, 16)}</td>
              <td><Status valor={p.status} /></td>
              <td>{av ? `${av.parecer}: ${av.observacao}` : "—"}</td>
              <td>{ct ? `R$ ${Number(ct.valorFinanciado).toFixed(2)} em ${ct.prazoMeses}x (${ct.situacao})` : "—"}</td>
              <td>
                {p.status === "EM_ANALISE" && <button onClick={() => editar(p)}>Editar</button>}
                {(p.status === "EM_ANALISE" || p.status === "APROVADO") &&
                  <button onClick={() => cancelar(p.id)}>Cancelar</button>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
}