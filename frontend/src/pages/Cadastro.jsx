import { useState } from "react";
import { api } from "../api.js";

const campos = [
  ["nome", "Nome"], ["email", "E-mail", "email"], ["senhaHash", "Senha", "password"],
  ["cpf", "CPF"], ["rg", "RG"], ["endereco", "Endereço"], ["profissao", "Profissão"]
];

export default function Cadastro({ aoVoltar }) {
  const [form, setForm] = useState({});
  const [erro, setErro] = useState("");

  async function salvar(e) {
    e.preventDefault();
    try {
      await api("/clientes", "POST", form);
      alert("Cadastro realizado! Faça login.");
      aoVoltar();
    } catch (err) { setErro(err.message); }
  }

  return (
    <form onSubmit={salvar}>
      <h1>Criar conta</h1>
      {erro && <p className="msg">{erro}</p>}
      {campos.map(([nome, rotulo, tipo = "text"]) => (
        <input key={nome} type={tipo} placeholder={rotulo} required value={form[nome] || ""}
          onChange={(e) => setForm({ ...form, [nome]: e.target.value })} />
      ))}
      <br />
      <button type="submit">Cadastrar</button>
      <button type="button" onClick={aoVoltar}>Voltar</button>
    </form>
  );
}