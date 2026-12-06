import { useState } from "react";
import { api } from "../api.js";

const campos = [["nome", "Nome"], ["email", "E-mail", "email"], ["cnpj", "CNPJ"], ["endereco", "Endereço"]];

export default function ContaAgente({ agente, aoSair, aoAtualizar }) {
  const [form, setForm] = useState({ ...agente, senhaHash: "" });
  const [editando, setEditando] = useState(false);
  const [msg, setMsg] = useState("");

  const mudar = (nome, valor) => setForm({ ...form, [nome]: valor });

  function cancelar() {
    setForm({ ...agente, senhaHash: "" });
    setEditando(false);
    setMsg("");
  }

  async function salvar(e) {
    e.preventDefault();
    try {
      const atualizado = await api("/agentes/me", "PUT", form);
      aoAtualizar(atualizado);
      setForm({ ...atualizado, senhaHash: "" });
      setEditando(false);
      setMsg("Dados salvos.");
    } catch (err) { setMsg(err.message); }
  }

  async function excluir() {
    if (!window.confirm("Excluir a conta do agente?")) return;
    try {
      await api("/agentes/me", "DELETE");
      aoSair();
    } catch (err) { setMsg(err.message); }
  }

  return (
    <>
      <h1>Conta do agente</h1>
      {msg && <p className="msg">{msg}</p>}
      <form onSubmit={salvar}>
        {campos.map(([nome, rotulo, tipo = "text"]) => (
          <label key={nome} style={{ display: "block" }}>
            {rotulo}: <input type={tipo} required disabled={!editando} value={form[nome] || ""}
              onChange={(e) => mudar(nome, e.target.value)} />
          </label>
        ))}
        <label style={{ display: "block" }}>
          Tipo: <select disabled={!editando} value={form.tipo} onChange={(e) => mudar("tipo", e.target.value)}>
            <option value="EMPRESA">Empresa</option>
            <option value="BANCO">Banco</option>
          </select>
        </label>
        {editando ? (
          <div key="editando">
            <label style={{ display: "block" }}>
              Nova senha (opcional): <input type="password" value={form.senhaHash}
                onChange={(e) => mudar("senhaHash", e.target.value)} />
            </label>
            <button type="submit">Salvar edição</button>
            <button type="button" onClick={cancelar}>Cancelar</button>
          </div>
        ) : (
          <div key="vendo">
            <button type="button" onClick={() => { setMsg(""); setEditando(true); }}>Editar</button>
          </div>
        )}
      </form>
      <button className="perigo" onClick={excluir}>Excluir minha conta</button>
    </>
  );
}