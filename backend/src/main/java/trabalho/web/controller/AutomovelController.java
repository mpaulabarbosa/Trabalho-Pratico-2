package trabalho.web.controller;

import trabalho.web.model.*;
import trabalho.web.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/automoveis")
public class AutomovelController {

    public record AutomovelView(String id, String marca, String modelo, Integer ano, String placa,
                                String matricula, String proprietarioId, String proprietarioNome,
                                String proprietarioTipo, boolean meu) {}

    private final AutomovelRepository automoveis;
    private final PedidoRepository pedidos;
    private final UsuarioRepository usuarios;

    public AutomovelController(AutomovelRepository automoveis, PedidoRepository pedidos, UsuarioRepository usuarios) {
        this.automoveis = automoveis;
        this.pedidos = pedidos;
        this.usuarios = usuarios;
    }

    private String eu(String clienteId, String agenteId) { return clienteId != null ? clienteId : agenteId; }

    @GetMapping
    public ResponseEntity<?> listar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                    @SessionAttribute(name = "agenteId", required = false) String agenteId) {
        String eu = eu(clienteId, agenteId);
        if (eu == null) return ResponseEntity.status(401).body("Faça login.");
        return ResponseEntity.ok(automoveis.findAll().stream().map(a -> view(a, eu)).toList());
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                       @SessionAttribute(name = "agenteId", required = false) String agenteId,
                                       @RequestBody Automovel d) {
        String eu = eu(clienteId, agenteId);
        if (eu == null) return ResponseEntity.status(401).body("Faça login.");
        validar(d, null);
        var novo = new Automovel(null, d.marca(), d.modelo(), d.ano(), d.placa(), d.matricula(), eu);
        return ResponseEntity.status(201).body(view(automoveis.save(novo), eu));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                    @SessionAttribute(name = "agenteId", required = false) String agenteId,
                                    @PathVariable String id, @RequestBody Automovel d) {
        String eu = eu(clienteId, agenteId);
        if (eu == null) return ResponseEntity.status(401).body("Faça login.");
        Automovel atual = doDono(id, eu);
        validar(d, atual.id());
        var novo = new Automovel(atual.id(), d.marca(), d.modelo(), d.ano(), d.placa(), d.matricula(), eu);
        return ResponseEntity.ok(view(automoveis.save(novo), eu));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                     @SessionAttribute(name = "agenteId", required = false) String agenteId,
                                     @PathVariable String id) {
        String eu = eu(clienteId, agenteId);
        if (eu == null) return ResponseEntity.status(401).body("Faça login.");
        Automovel atual = doDono(id, eu);
        if (pedidos.existsByAutomovelIdAndStatusIn(id,
                List.of(StatusPedido.EM_ANALISE, StatusPedido.APROVADO, StatusPedido.EM_EXECUCAO))) {
            throw new IllegalArgumentException("Há pedidos ativos para este automóvel.");
        }
        automoveis.delete(atual);
        return ResponseEntity.noContent().build();
    }

    private Automovel doDono(String id, String eu) {
        return automoveis.findById(id).filter(a -> eu.equals(a.proprietarioId()))
                .orElseThrow(() -> new NoSuchElementException("Automóvel não encontrado."));
    }

    private void validar(Automovel d, String idAtual) {
        if (vazio(d.marca()) || vazio(d.modelo()) || vazio(d.placa()) || vazio(d.matricula()) || d.ano() == null) {
            throw new IllegalArgumentException("Preencha todos os dados.");
        }
        automoveis.findFirstByPlaca(d.placa()).ifPresent(o -> {
            if (!o.id().equals(idAtual)) throw new IllegalArgumentException("Placa já cadastrada.");
        });
    }

    private AutomovelView view(Automovel a, String eu) {
        Usuario dono = a.proprietarioId() == null ? null : usuarios.findById(a.proprietarioId()).orElse(null);
        String tipo = dono instanceof Agente ag ? (ag.getTipo() == TipoAgente.BANCO ? "Banco" : "Empresa")
                : dono instanceof Cliente ? "Cliente" : "—";
        return new AutomovelView(a.id(), a.marca(), a.modelo(), a.ano(), a.placa(), a.matricula(),
                a.proprietarioId(), dono != null ? dono.getNome() : "(removido)", tipo,
                eu.equals(a.proprietarioId()));
    }

    private boolean vazio(String s) { return s == null || s.isBlank(); }
}