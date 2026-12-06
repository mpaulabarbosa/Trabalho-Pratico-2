import { useState } from "react";
import { api } from "../api.js";
import MeusDados from "./MeusDados.jsx";

export default function MinhaConta({ cliente, aoSair, aoAtualizar }) {
  const [vinculos, setVinculos] = useState(cliente.vinculosEmpregaticios || []);
  const [msg, setMsg] = useState("");

  const mudar = (i, campo, valor) =>
    setVinculos(vinculos.map((v, j) => (j === i ? { ...v, [campo]: valor } : v)));

  async function salvar(e) {
    e.preventDefault();
    try {
      await api("/clientes/me/vinculos", "PUT", vinculos);
      setMsg("Rendimentos salvos.");
    } catch (err) { setMsg(err.message); }
  }

  async function sair() {
    await api("/clientes/logout", "POST");
    aoSair();
  }

  async function excluir() {
    if (!window.confirm("Excluir sua conta?")) return;
    try {
      await api("/clientes/me", "DELETE");
      aoSair();
    } catch (err) { setMsg(err.message); }
  }

  return (
    <>
      <h1>Olá, {cliente.nome}</h1>
      <MeusDados cliente={cliente} aoAtualizar={aoAtualizar} />
      {msg && <p className="msg">{msg}</p>}

      <form onSubmit={salvar}>
        <h2>Rendimentos (máximo 3)</h2>
        {vinculos.map((v, i) => (
          <div key={i}>
            <input placeholder="Empregador" required value={v.entidadeEmpregadora || ""}
              onChange={(e) => mudar(i, "entidadeEmpregadora", e.target.value)} />
            <input type="number" min="0" step="0.01" placeholder="Rendimento" required value={v.rendimento ?? ""}
              onChange={(e) => mudar(i, "rendimento", e.target.value)} />
            <button type="button" onClick={() => setVinculos(vinculos.filter((_, j) => j !== i))}>Remover</button>
          </div>
        ))}
        <button type="button" disabled={vinculos.length >= 3} onClick={() => setVinculos([...vinculos, {}])}>
          Adicionar
        </button>
        <button type="submit">Salvar rendimentos</button>
      </form>

      <hr />
      <button onClick={sair}>Sair</button>
      <button className="perigo" onClick={excluir}>Excluir minha conta</button>
    </>
  );
}