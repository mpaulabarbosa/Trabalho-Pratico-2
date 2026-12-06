import { useEffect, useState } from "react";
import { api } from "../api.js";

const campos = [["marca", "Marca"], ["modelo", "Modelo"], ["ano", "Ano", "number"],
  ["placa", "Placa"], ["matricula", "Matrícula"]];

export default function Automoveis() {
  const [lista, setLista] = useState([]);
  const [form, setForm] = useState({});
  const [editando, setEditando] = useState(null);
  const [msg, setMsg] = useState("");

  const carregar = () => api("/automoveis").then(setLista).catch((e) => setMsg(e.message));
  useEffect(() => { carregar(); }, []);

  function limpar() { setForm({}); setEditando(null); }

  async function salvar(e) {
    e.preventDefault();
    try {
      const dados = { ...form, ano: Number(form.ano) };
      await api(editando ? `/automoveis/${editando}` : "/automoveis", editando ? "PUT" : "POST", dados);
      setMsg(editando ? "Automóvel atualizado." : "Automóvel cadastrado.");
      limpar();
      carregar();
    } catch (err) { setMsg(err.message); }
  }

  function editar(a) {
    setEditando(a.id);
    setForm({ marca: a.marca, modelo: a.modelo, ano: a.ano, placa: a.placa, matricula: a.matricula });
    window.scrollTo(0, 0);
  }

  async function excluir(a) {
    if (!window.confirm(`Excluir ${a.marca} ${a.modelo}?`)) return;
    try {
      await api(`/automoveis/${a.id}`, "DELETE");
      setMsg("Automóvel excluído.");
      carregar();
    } catch (err) { setMsg(err.message); }
  }

  return (
    <>
      <h1>Automóveis</h1>
      {msg && <p className="msg">{msg}</p>}
      <form onSubmit={salvar}>
        <h2>{editando ? "Editar automóvel" : "Cadastrar automóvel"}</h2>
        <p><small>Você será registrado como o proprietário.</small></p>
        {campos.map(([nome, rotulo, tipo = "text"]) => (
          <input key={nome} type={tipo} placeholder={rotulo} required value={form[nome] ?? ""}
            onChange={(e) => setForm({ ...form, [nome]: e.target.value })} />
        ))}
        <button type="submit">{editando ? "Salvar edição" : "Cadastrar"}</button>
        {editando && <button type="button" onClick={limpar}>Cancelar edição</button>}
      </form>

      <table>
        <thead>
          <tr><th>Marca</th><th>Modelo</th><th>Ano</th><th>Placa</th><th>Matrícula</th><th>Proprietário</th><th>Ações</th></tr>
        </thead>
        <tbody>
          {lista.map((a) => (
            <tr key={a.id}>
              <td>{a.marca}</td><td>{a.modelo}</td><td>{a.ano}</td><td>{a.placa}</td><td>{a.matricula}</td>
              <td>{a.proprietarioNome} ({a.proprietarioTipo}){a.meu && " — você"}</td>
              <td>
                {a.meu && <>
                  <button onClick={() => editar(a)}>Editar</button>
                  <button className="perigo" onClick={() => excluir(a)}>Excluir</button>
                </>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
}