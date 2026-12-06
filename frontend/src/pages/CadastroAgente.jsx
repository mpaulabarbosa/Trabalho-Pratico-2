import { useState } from "react";
import { api } from "../api.js";

const campos = [
  ["nome", "Nome"], ["email", "E-mail", "email"], ["senhaHash", "Senha", "password"],
  ["cnpj", "CNPJ"], ["endereco", "Endereço"]
];

export default function CadastroAgente({ aoVoltar }) {
  const [form, setForm] = useState({ tipo: "EMPRESA" });
  const [erro, setErro] = useState("");

  async function salvar(e) {
    e.preventDefault();
    try {
      await api("/agentes", "POST", form);
      alert("Agente cadastrado! Faça login.");
      aoVoltar();
    } catch (err) { setErro(err.message); }
  }

  return (
    <form onSubmit={salvar}>
      <h1>Criar conta de agente</h1>
      {erro && <p className="msg">{erro}</p>}
      {campos.map(([nome, rotulo, tipo = "text"]) => (
        <input key={nome} type={tipo} placeholder={rotulo} required value={form[nome] || ""}
          onChange={(e) => setForm({ ...form, [nome]: e.target.value })} />
      ))}
      <select value={form.tipo} onChange={(e) => setForm({ ...form, tipo: e.target.value })}>
        <option value="EMPRESA">Empresa</option>
        <option value="BANCO">Banco</option>
      </select>
      <br />
      <button type="submit">Cadastrar</button>
      <button type="button" onClick={aoVoltar}>Voltar</button>
    </form>
  );
}