import { useState } from "react";
import { api } from "../api.js";

export default function Login({ aoEntrar, aoCadastrar }) {
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [erro, setErro] = useState("");

  async function entrar(e) {
    e.preventDefault();
    try {
      aoEntrar(await api("/clientes/login", "POST", { email, senhaHash: senha }));
    } catch (err) { setErro(err.message); }
  }

  return (
    <form onSubmit={entrar}>
      <h1>Login do cliente</h1>
      {erro && <p className="msg">{erro}</p>}
      <input type="email" placeholder="E-mail" required value={email} onChange={(e) => setEmail(e.target.value)} />
      <input type="password" placeholder="Senha" required value={senha} onChange={(e) => setSenha(e.target.value)} />
      <button type="submit">Entrar</button>
      <button type="button" onClick={aoCadastrar}>Criar conta</button>
    </form>
  );
}