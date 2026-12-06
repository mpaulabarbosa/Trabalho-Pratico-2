# Sistema de Aluguel de Carros

## Status do Projeto
 Sprint 3: protótipo funcional. Estão implementados o cadastro e a consulta de clientes, agentes e automóveis, a criação de pedidos de aluguel, a consulta do status, a avaliação financeira pelos agentes e o contrato de crédito.

## Índices
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
  - [Exemplos de diagramas](#exemplos-de-diagramas)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Instalação de Dependências](#-instalação-de-dependências)
    - [Front-end (React)](#front-end-react)
    - [Back-end (Spring Boot)](#back-end-spring-boot)
  - [Inicialização do Banco de Dados (MongoDB)](#-inicialização-do-banco-de-dados-mongodb)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
    - [Terminal 1: Back-end (Spring Boot)](#terminal-1-back-end-spring-boot)
    - [Terminal 2: Front-end (React, Vite)](#terminal-2-front-end-react-vite)
    - [Passos para build, inicialização e execução](#-passos-para-build-inicialização-e-execução)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Demonstração](#-demonstração)
  - [Aplicativo Mobile](#-aplicativo-mobile)
  - [Aplicação Web](#-aplicação-web)
  - [Exemplo de saída no Terminal (para Back-end, API, CLI)](#-exemplo-de-saída-no-terminal-para-back-end-api-cli)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

## Links Úteis
- [Repositório](https://github.com/mpaulabarbosa/Trabalho-Pratico-2)
- [MongoDB Atlas](https://www.mongodb.com/atlas)

## Sobre o Projeto
Aplicação web para gestão de aluguel de automóveis, com dois perfis previstos: **Cliente**, que mantém seu cadastro e seus pedidos, e **Agente** (empresa ou banco), que analisa financeiramente os pedidos.

## Funcionalidades Principais

**Implementadas**
- Clientes: cadastro, login, consulta, edição e exclusão da própria conta; até 3 vínculos empregatícios com rendimentos.
- Agentes: cadastro com nome, e-mail, CNPJ, endereço e tipo (EMPRESA ou BANCO); login, edição e exclusão da própria conta.
- Automóveis: cadastro, consulta, edição e exclusão. O proprietário é o usuário logado (cliente, empresa ou banco), e só ele pode editar ou excluir o automóvel.
- Pedidos de aluguel: o cliente cria, consulta, edita (enquanto em análise) e cancela os seus pedidos, e acompanha o status e a avaliação.
- Avaliação financeira: o agente vê os pedidos em análise com os rendimentos do cliente, registra o parecer (aprovado ou reprovado) e a justificativa, e o status do pedido é atualizado.
- Contrato de crédito: um agente do tipo banco concede crédito a um pedido aprovado, define valor e prazo e acompanha a situação do crédito.
- Execução: o agente que aprovou o pedido o coloca em execução.

| Status do pedido (planejado) | Significado |
|---|---|
| EM_ANALISE | Aguardando avaliação |
| APROVADO | Aprovado financeiramente |
| REPROVADO | Recusado na análise |
| CANCELADO | Cancelado pelo cliente; não pode ser aprovado nem executado |
| EM_EXECUCAO | Contrato em execução |

## Tecnologias Utilizadas
- Java e Spring Boot 4.2.0
- Spring Data MongoDB e MongoDB Atlas
- Spring Security Crypto (BCrypt)
- React 18, React Router e Vite

## Arquitetura
O front-end React consome a API REST em Spring Boot, organizada em Controller, Service, Repository e Model. O login usa sessão HTTP.

### Exemplos de diagramas

![Diagrama de Classes](docs/TerceiraVersao/DiagramaClassesFinal.jpg)

![Diagrama de Componentes](docs/PrimeiraVersao/DiagramaComponentes.jpg)


## Instalação e Execução

### Pré-requisitos
- JDK compatível com a versão definida no `pom.xml`
- Node.js (versão LTS)
- Git
- Acesso a um banco MongoDB

### Instalação de Dependências

```bash
git clone https://github.com/mpaulabarbosa/Trabalho-Pratico-2.git
cd Trabalho-Pratico-2
```

#### Front-end (React)
```bash
cd frontend
npm install
cd ..
```

#### Back-end (Spring Boot)
```bash
./mvnw clean compile
```

### Inicialização do Banco de Dados (MongoDB)
Não há scripts de criação. As coleções são criadas quando o primeiro dado é salvo. No Atlas, o IP de quem executa precisa estar liberado em **Network Access**.

### Como Executar a Aplicação

#### Terminal 1: Back-end (Spring Boot)
```bash
./mvnw spring-boot:run
```
No PowerShell ou CMD: `.\mvnw.cmd spring-boot:run`

#### Terminal 2: Front-end (React, Vite)
```bash
cd frontend
npm run dev
```
Acesse http://localhost:5173 ou http://localhost:5173/login

#### Passos para build, inicialização e execução
```bash
./mvnw clean package -DskipTests
cd frontend
npm run build
```

## Deploy
A aplicação ainda não foi publicada.

## Estrutura de Pastas
```
.
├── docs/                      # diagramas
│   ├── PrimeiraVersao/
│   └── SegundaVersao/
├── frontend/
│   ├── src/
│   │   ├── pages/             # telas
│   │   ├── routes/            # AppRoutes.jsx
│   │   ├── api.js
│   │   └── App.jsx
│   ├── package.json
│   └── vite.config.js
├── frontend/
│   ├── src/main/java/ 
│   ├── src/main/java/             # controller, service, repository, model
│   ├── src/main/resources/        # application.properties
│   └── pom.xml
└── README.md
```

## Demonstração

### Aplicação Web
| Tela | Rota |
|---|---|
| Login | `/login` |
| Cadastro | `/cadastro` |
| Minha conta | `/conta` |

### Exemplo de saída no Terminal (para Back-end, API, CLI)
Trecho ilustrativo:
```
Tomcat started on port 8080 (http)
Started WebApplication in X seconds
```

| Método | Rota | Ação |
|---|---|---|
| POST | `/api/clientes` | Cadastrar |
| POST | `/api/clientes/login` | Entrar |
| POST | `/api/clientes/logout` | Sair |
| GET | `/api/clientes/me` | Consultar |
| PUT | `/api/clientes/me` | Editar dados |
| PUT | `/api/clientes/me/vinculos` | Editar rendimentos |
| DELETE | `/api/clientes/me` | Excluir conta |

## Testes
Roteiro de teste manual:
1. Criar uma conta e entrar.
2. Editar os dados cadastrais.
3. Salvar até três rendimentos.
4. Sair, entrar novamente e conferir os dados.
5. Tentar cadastrar e-mail ou CPF repetido.
6. Excluir a conta.

## Documentações utilizadas
- [Spring Boot](https://docs.spring.io/spring-boot/)
- [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
- [React](https://react.dev/)
- [Vite](https://vite.dev/)
- [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)

## Autora
- [Maria Paula Barbosa](https://github.com/mpaulabarbosa)

## Contribuição
Projeto acadêmico. Sugestões podem ser enviadas por *issues* ou *pull requests*.

## Agradecimentos
Ao(à) professor(a) da disciplina.

## Licença
Projeto desenvolvido para fins acadêmicos. Nenhuma licença de código aberto foi definida.