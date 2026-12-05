import { useEffect, useState } from "react";
import { BrowserRouter, Routes, Route, Navigate, useNavigate } from "react-router-dom";
import { api } from "../api.js";
import Login from "../pages/Login.jsx";
import Cadastro from "../pages/Cadastro.jsx";
import MinhaConta from "../pages/MinhaConta.jsx";

function Telas() {
  const navigate = useNavigate();
  const [cliente, setCliente] = useState(null);
  const [carregando, setCarregando] = useState(true);

  useEffect(() => {
    api("/clientes/me")
      .then(setCliente)
      .catch(() => {})
      .finally(() => setCarregando(false));
  }, []);

  if (carregando) return <p>Carregando...</p>;

  return (
    <Routes>
      <Route path="/login" element={
        cliente
          ? <Navigate to="/conta" replace />
          : <Login aoEntrar={setCliente} aoCadastrar={() => navigate("/cadastro")} />
      } />

      <Route path="/cadastro" element={
        cliente
          ? <Navigate to="/conta" replace />
          : <Cadastro aoVoltar={() => navigate("/login")} />
      } />

      <Route path="/conta" element={
        cliente
          ? <MinhaConta cliente={cliente} aoSair={() => setCliente(null)} aoAtualizar={setCliente} />
          : <Navigate to="/login" replace />
      } />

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