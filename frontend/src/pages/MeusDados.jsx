import { useState } from "react";
import { api } from "../api.js";

const campos = [
  ["nome", "Nome"], ["email", "E-mail", "email"], ["cpf", "CPF"], ["rg", "RG"],
  ["endereco", "Endereço"], ["profissao", "Profissão"]
];

export default function MeusDados({ cliente, aoAtualizar }) {
  const [form, setForm] = useState({ ...cliente, senhaHash: "" });
  const [editando, setEditando] = useState(false);
  const [msg, setMsg] = useState("");

  const mudar = (nome, valor) => setForm({ ...form, [nome]: valor });

  function comecar() {
    setForm({ ...cliente, senhaHash: "" });
    setMsg("");
    setEditando(true);
  }

  function cancelar() {
    setForm({ ...cliente, senhaHash: "" });
    setMsg("");
    setEditando(false);
  }

  async function salvar(e) {
    e.preventDefault();
    try {
      const atualizado = await api("/clientes/me", "PUT", form);
      aoAtualizar(atualizado);
      setForm({ ...atualizado, senhaHash: "" });
      setEditando(false);
      setMsg("Dados salvos.");
    } catch (err) { setMsg(err.message); }
  }

  return (
    <form onSubmit={salvar}>
      <h2>Meus dados</h2>
      {msg && <p className="msg">{msg}</p>}

      {campos.map(([nome, rotulo, tipo = "text"]) => (
        <label key={nome} style={{ display: "block" }}>
          {rotulo}: <input type={tipo} required disabled={!editando} value={form[nome] || ""}
            onChange={(e) => mudar(nome, e.target.value)} />
        </label>
      ))}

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
          <button type="button" onClick={comecar}>Editar</button>
        </div>
      )}
    </form>
  );
}