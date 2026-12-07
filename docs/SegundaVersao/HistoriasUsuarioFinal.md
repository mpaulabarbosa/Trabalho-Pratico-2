# Histórias de Usuário

## Perfil Cliente

**Como** Cliente, **eu quero** me cadastrar informando nome, e-mail, senha, CPF, RG, endereço, profissão e até 3 vínculos de rendimento (entidade empregadora e valor), **para** poder solicitar pedidos de aluguel.

**Como** Cliente, **eu quero** consultar, editar e excluir meus dados e meus vínculos de rendimento, **para** mantê-los atualizados ou encerrar minha conta.

**Como** Cliente, **eu quero** criar um pedido escolhendo um automóvel e o período desejado, **para** que ele seja submetido à análise financeira.

**Como** Cliente, **eu quero** consultar meus pedidos com o status atual, a avaliação financeira (parecer e justificativa) e o contrato de crédito, quando existir, **para** acompanhar o andamento da solicitação.

**Como** Cliente, **eu quero** editar automóvel e período de um pedido, **para** corrigir informações antes da análise.

**Como** Cliente, **eu quero** cancelar um pedido meu, **para** desistir da solicitação.

## Perfil Agente (empresa ou banco)

**Como** Agente, **eu quero** me cadastrar informando nome, e-mail, senha, CNPJ, endereço e tipo (empresa ou banco), **para** analisar pedidos de aluguel.

**Como** Agente, **eu quero** consultar, editar e excluir os dados da minha conta, **para** mantê-los atualizados ou encerrar meu cadastro.

**Como** Agente, **eu quero** ver a lista de pedidos `EM_ANALISE` com os dados do cliente, o automóvel, o período e os rendimentos por entidade empregadora, **para** embasar a análise financeira.

**Como** Agente, **eu quero** registrar um parecer (aprovado ou reprovado) com uma justificativa, **para** decidir sobre a solicitação de aluguel.

**Como** Agente que aprovou um pedido, **eu quero** colocá-lo em execução, **para** confirmar o início do contrato.

**Como** Agente do tipo **banco**, **eu quero** conceder um contrato de crédito para um pedido aprovado, informando valor financiado e prazo em meses, **para** formalizar as condições financeiras da operação.

**Como** Agente do tipo **banco**, **eu quero** atualizar a situação dos contratos que concedi (`CONCEDIDO`, `EM_PAGAMENTO`, `QUITADO`, `CANCELADO`), **para** refletir o andamento do financiamento.

## Perfis Cliente e Agente

**Como** Cliente ou Agente, **eu quero** entrar no sistema com e-mail e senha, **para** acessar apenas as funcionalidades do meu perfil.

**Como** Cliente ou Agente, **eu quero** cadastrar, editar e excluir automóveis (marca, modelo, ano, placa e matrícula), **para** disponibilizá-los para aluguel.

**Como** Cliente ou Agente, **eu quero** consultar a lista de automóveis com seu proprietário, **para** escolher qual alugar ou conferir o que cadastrei.