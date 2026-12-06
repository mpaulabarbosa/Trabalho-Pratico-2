package trabalho.web.service;

import trabalho.web.model.*;
import trabalho.web.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PedidoService {

    public record PedidoDetalhe(PedidoAluguel pedido, Cliente cliente, Automovel automovel,
                                AvaliacaoFinanceira avaliacao, ContratoCredito contrato) {}

    private final PedidoRepository pedidos;
    private final AutomovelRepository automoveis;
    private final AvaliacaoRepository avaliacoes;
    private final ContratoRepository contratos;
    private final UsuarioRepository usuarios;

    public PedidoService(PedidoRepository pedidos, AutomovelRepository automoveis,
                         AvaliacaoRepository avaliacoes, ContratoRepository contratos,
                         UsuarioRepository usuarios) {
        this.pedidos = pedidos;
        this.automoveis = automoveis;
        this.avaliacoes = avaliacoes;
        this.contratos = contratos;
        this.usuarios = usuarios;
    }

    public PedidoDetalhe criar(String clienteId, String automovelId, LocalDate inicio, LocalDate fim) {
        validar(clienteId, automovelId, inicio, fim);
        PedidoAluguel p = new PedidoAluguel();
        p.setClienteId(clienteId);
        p.setAutomovelId(automovelId);
        p.setDataInicio(inicio);
        p.setDataFim(fim);
        p.setDataCriacao(LocalDateTime.now());
        p.setStatus(StatusPedido.EM_ANALISE);
        return detalhe(pedidos.save(p));
    }

    public List<PedidoDetalhe> doCliente(String clienteId) {
        return pedidos.findByClienteIdOrderByDataCriacaoDesc(clienteId).stream().map(this::detalhe).toList();
    }

    public PedidoDetalhe editar(String id, String clienteId, String automovelId, LocalDate inicio, LocalDate fim) {
        PedidoAluguel p = doDono(id, clienteId);
        if (p.getStatus() != StatusPedido.EM_ANALISE) {
            throw new IllegalArgumentException("Só é possível editar pedidos em análise.");
        }
        validar(clienteId, automovelId, inicio, fim);
        p.setAutomovelId(automovelId);
        p.setDataInicio(inicio);
        p.setDataFim(fim);
        return detalhe(pedidos.save(p));
    }

    public PedidoDetalhe cancelar(String id, String clienteId) {
        PedidoAluguel p = doDono(id, clienteId);
        if (p.getStatus() != StatusPedido.EM_ANALISE && p.getStatus() != StatusPedido.APROVADO) {
            throw new IllegalArgumentException("Este pedido não pode mais ser cancelado.");
        }
        p.setStatus(StatusPedido.CANCELADO);
        pedidos.save(p);
        contratos.findFirstByPedidoId(id).ifPresent(c -> contratos.save(new ContratoCredito(
                c.id(), c.pedidoId(), c.bancoId(), c.valorFinanciado(), c.prazoMeses(), SituacaoCredito.CANCELADO)));
        return detalhe(p);
    }

    public List<PedidoDetalhe> pendentes() {
        return pedidos.findByStatusOrderByDataCriacaoAsc(StatusPedido.EM_ANALISE)
                .stream().map(this::detalhe).toList();
    }

    public List<PedidoDetalhe> aprovados() {
        return pedidos.findByStatusInOrderByDataCriacaoDesc(
                List.of(StatusPedido.APROVADO, StatusPedido.EM_EXECUCAO)).stream().map(this::detalhe).toList();
    }

    public PedidoDetalhe avaliar(String pedidoId, String agenteId, Parecer parecer, String observacao) {
        if (parecer == null) throw new IllegalArgumentException("Informe o parecer.");
        if (observacao == null || observacao.isBlank()) throw new IllegalArgumentException("Informe a justificativa.");
        PedidoAluguel p = pedidos.findById(pedidoId)
                .orElseThrow(() -> new NoSuchElementException("Pedido não encontrado."));
        if (p.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado não pode ser avaliado.");
        }
        if (p.getStatus() != StatusPedido.EM_ANALISE) {
            throw new IllegalArgumentException("Este pedido já foi avaliado.");
        }
        avaliacoes.save(new AvaliacaoFinanceira(null, pedidoId, agenteId, LocalDateTime.now(), parecer, observacao));
        p.setAgenteId(agenteId);
        p.setStatus(parecer == Parecer.APROVADO ? StatusPedido.APROVADO : StatusPedido.REPROVADO);
        return detalhe(pedidos.save(p));
    }

    public PedidoDetalhe executar(String id, String agenteId) {
        PedidoAluguel p = pedidos.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Pedido não encontrado."));
        if (p.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado não pode ser colocado em execução.");
        }
        if (p.getStatus() != StatusPedido.APROVADO) {
            throw new IllegalArgumentException("Só pedidos aprovados podem entrar em execução.");
        }
        if (!agenteId.equals(p.getAgenteId())) {
            throw new IllegalArgumentException("Apenas o agente que aprovou o pedido pode colocá-lo em execução.");
        }
        p.setStatus(StatusPedido.EM_EXECUCAO);
        return detalhe(pedidos.save(p));
    }

    private PedidoAluguel doDono(String id, String clienteId) {
        return pedidos.findById(id)
                .filter(p -> clienteId.equals(p.getClienteId()))
                .orElseThrow(() -> new NoSuchElementException("Pedido não encontrado."));
    }

    private void validar(String clienteId, String automovelId, LocalDate inicio, LocalDate fim) {
        if (automovelId == null) throw new IllegalArgumentException("Escolha um automóvel válido.");
        Automovel carro = automoveis.findById(automovelId)
                .orElseThrow(() -> new IllegalArgumentException("Escolha um automóvel válido."));
        if (clienteId.equals(carro.proprietarioId())) {
            throw new IllegalArgumentException("Você não pode alugar o seu próprio automóvel.");
        }
        if (inicio == null || fim == null) throw new IllegalArgumentException("Informe o período.");
        if (inicio.isBefore(LocalDate.now())) throw new IllegalArgumentException("A data de início não pode ser no passado.");
        if (fim.isBefore(inicio)) throw new IllegalArgumentException("A data final não pode ser anterior à inicial.");
    }

    private PedidoDetalhe detalhe(PedidoAluguel p) {
        Cliente cliente = usuarios.findById(p.getClienteId())
                .map(u -> u instanceof Cliente c ? c : null).orElse(null);
        Automovel carro = automoveis.findById(p.getAutomovelId()).orElse(null);
        AvaliacaoFinanceira av = avaliacoes.findFirstByPedidoIdOrderByDataAnaliseDesc(p.getId()).orElse(null);
        ContratoCredito ct = contratos.findFirstByPedidoId(p.getId()).orElse(null);
        return new PedidoDetalhe(p, cliente, carro, av, ct);
    }
}