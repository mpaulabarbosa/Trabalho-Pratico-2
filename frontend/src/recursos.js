export const recursos = [
  {
    titulo: "Clientes",
    url: "/api/clientes",
    campos: [
      { nome: "nome", rotulo: "Nome" },
      { nome: "email", rotulo: "E-mail", tipo: "email" },
      { nome: "senhaHash", rotulo: "Senha", tipo: "password" },
      { nome: "cpf", rotulo: "CPF" },
      { nome: "rg", rotulo: "RG" },
      { nome: "endereco", rotulo: "Endereço" },
      { nome: "profissao", rotulo: "Profissão" },
      {
        nome: "vinculosEmpregaticios", rotulo: "Vínculos", tipo: "lista", max: 3,
        campos: [
          { nome: "entidadeEmpregadora", rotulo: "Entidade empregadora" },
          { nome: "rendimento", rotulo: "Rendimento", tipo: "number" }
        ]
      }
    ]
  },
];