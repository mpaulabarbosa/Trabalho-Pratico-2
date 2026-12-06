package trabalho.web.service;

import trabalho.web.model.*;
import trabalho.web.repository.*;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class ContratoService {
    private final ContratoRepository contratos;
    private final PedidoRepository pedidos;
    private final UsuarioRepository usuarios;

    public ContratoService(ContratoRepository contratos, PedidoRepository pedidos, UsuarioRepository usuarios) {
        this.contratos = contratos;
        this.pedidos = pedidos;
        this.usuarios = usuarios;
    }

    public ContratoCredito criar(String agenteId, String pedidoId, Double valor, Integer prazo) {
        Agente banco = usuarios.findById(agenteId).map(u -> u instanceof Agente a ? a : null).orElse(null);
        if (banco == null || banco.getTipo() != TipoAgente.BANCO) {
            throw new IllegalArgumentException("Apenas agentes do tipo banco podem conceder crédito.");
        }
        PedidoAluguel p = pedidos.findById(pedidoId)
                .orElseThrow(() -> new NoSuchElementException("Pedido não encontrado."));
        if (p.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado não pode ter contrato de crédito.");
        }
        if (p.getStatus() != StatusPedido.APROVADO) {
            throw new IllegalArgumentException("O pedido precisa estar aprovado.");
        }
        if (contratos.findFirstByPedidoId(pedidoId).isPresent()) {
            throw new IllegalArgumentException("Este pedido já possui contrato de crédito.");
        }
        if (valor == null || valor <= 0) throw new IllegalArgumentException("Informe um valor financiado maior que zero.");
        if (prazo == null || prazo <= 0) throw new IllegalArgumentException("Informe um prazo maior que zero.");
        return contratos.save(new ContratoCredito(null, pedidoId, agenteId, valor, prazo, SituacaoCredito.CONCEDIDO));
    }

    public ContratoCredito atualizarSituacao(String agenteId, String id, SituacaoCredito situacao) {
        if (situacao == null) throw new IllegalArgumentException("Informe a situação.");
        ContratoCredito c = contratos.findById(id)
                .filter(x -> agenteId.equals(x.bancoId()))
                .orElseThrow(() -> new NoSuchElementException("Contrato não encontrado."));
        PedidoAluguel p = pedidos.findById(c.pedidoId()).orElse(null);
        if (p != null && p.getStatus() == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Pedido cancelado: o contrato não pode ser alterado.");
        }
        return contratos.save(new ContratoCredito(c.id(), c.pedidoId(), c.bancoId(),
                c.valorFinanciado(), c.prazoMeses(), situacao));
    }
}