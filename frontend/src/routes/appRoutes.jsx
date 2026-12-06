import { useEffect, useState } from "react";
import { BrowserRouter, Routes, Route, Navigate, NavLink, Outlet, useNavigate } from "react-router-dom";
import { api } from "../api.js";
import Login from "../pages/Login.jsx";
import Cadastro from "../pages/Cadastro.jsx";
import CadastroAgente from "../pages/CadastroAgente.jsx";
import MinhaConta from "../pages/MinhaConta.jsx";
import ContaAgente from "../pages/ContaAgente.jsx";
import PedidosCliente from "../pages/PedidosCliente.jsx";
import Avaliacoes from "../pages/Avaliacoes.jsx";
import Contratos from "../pages/Contratos.jsx";
import Automoveis from "../pages/Automoveis.jsx";

function Menu({ usuario, aoSair }) {
  const cliente = usuario.perfil === "CLIENTE";

  async function sair() {
    await api(cliente ? "/clientes/logout" : "/agentes/logout", "POST");
    aoSair();
  }

  return (
    <>
      <nav>
        {cliente ? (
          <>
            <NavLink to="/conta">Minha conta</NavLink>
            <NavLink to="/pedidos">Meus pedidos</NavLink>
          </>
        ) : (
          <>
            <NavLink to="/avaliacoes">Avaliações</NavLink>
            <NavLink to="/contratos">Contratos</NavLink>
            <NavLink to="/conta">Minha conta</NavLink>
          </>
        )}
        <NavLink to="/automoveis">Automóveis</NavLink>
        <button onClick={sair}>Sair</button>
      </nav>
      <Outlet />
    </>
  );
}

function Telas() {
  const navigate = useNavigate();
  const [usuario, setUsuario] = useState(null);
  const [carregando, setCarregando] = useState(true);

  useEffect(() => {
    api("/clientes/me")
      .catch(() => api("/agentes/me"))
      .then(setUsuario)
      .catch(() => {})
      .finally(() => setCarregando(false));
  }, []);

  if (carregando) return <p>Carregando...</p>;

  const cliente = usuario?.perfil === "CLIENTE";
  const agente = usuario?.perfil === "AGENTE";
  const inicio = agente ? "/avaliacoes" : "/conta";
  const sair = () => setUsuario(null);

  return (
    <Routes>
      <Route path="/login" element={
        usuario ? <Navigate to={inicio} replace />
          : <Login aoEntrar={setUsuario}
              aoCadastrar={() => navigate("/cadastro")}
              aoCadastrarAgente={() => navigate("/cadastro-agente")} />
      } />
      <Route path="/cadastro" element={<Cadastro aoVoltar={() => navigate("/login")} />} />
      <Route path="/cadastro-agente" element={<CadastroAgente aoVoltar={() => navigate("/login")} />} />

      <Route element={usuario ? <Menu usuario={usuario} aoSair={sair} /> : <Navigate to="/login" replace />}>
        <Route path="/conta" element={
          cliente ? <MinhaConta cliente={usuario} aoSair={sair} aoAtualizar={setUsuario} />
            : agente ? <ContaAgente agente={usuario} aoSair={sair} aoAtualizar={setUsuario} />
            : <Navigate to="/login" replace />
        } />
        <Route path="/pedidos" element={cliente ? <PedidosCliente /> : <Navigate to={inicio} replace />} />
        <Route path="/avaliacoes" element={agente ? <Avaliacoes /> : <Navigate to={inicio} replace />} />
        <Route path="/contratos" element={agente ? <Contratos agente={usuario} /> : <Navigate to={inicio} replace />} />
        <Route path="/automoveis" element={<Automoveis />} />
      </Route>

      <Route path="*" element={<Navigate to="/login" replace />} />
    </Routes>
  );
}

export default function AppRoutes() {
  return (
    <BrowserRouter>
      <Telas />
    </BrowserRouter>
  );
}