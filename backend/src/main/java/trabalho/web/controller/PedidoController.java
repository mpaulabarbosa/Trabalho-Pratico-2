package trabalho.web.controller;

import trabalho.web.model.Parecer;
import trabalho.web.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    public record PedidoReq(String automovelId, LocalDate dataInicio, LocalDate dataFim) {}
    public record AvaliacaoReq(Parecer parecer, String observacao) {}

    private final PedidoService service;

    public PedidoController(PedidoService service) { this.service = service; }

    private ResponseEntity<String> naoCliente() { return ResponseEntity.status(401).body("Entre como cliente."); }
    private ResponseEntity<String> naoAgente() { return ResponseEntity.status(401).body("Entre como agente."); }

    @PostMapping
    public ResponseEntity<?> criar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                   @RequestBody PedidoReq r) {
        if (clienteId == null) return naoCliente();
        return ResponseEntity.status(201).body(service.criar(clienteId, r.automovelId(), r.dataInicio(), r.dataFim()));
    }

    @GetMapping("/meus")
    public ResponseEntity<?> meus(@SessionAttribute(name = "clienteId", required = false) String clienteId) {
        if (clienteId == null) return naoCliente();
        return ResponseEntity.ok(service.doCliente(clienteId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                    @PathVariable String id, @RequestBody PedidoReq r) {
        if (clienteId == null) return naoCliente();
        return ResponseEntity.ok(service.editar(id, clienteId, r.automovelId(), r.dataInicio(), r.dataFim()));
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelar(@SessionAttribute(name = "clienteId", required = false) String clienteId,
                                      @PathVariable String id) {
        if (clienteId == null) return naoCliente();
        return ResponseEntity.ok(service.cancelar(id, clienteId));
    }

    @GetMapping("/pendentes")
    public ResponseEntity<?> pendentes(@SessionAttribute(name = "agenteId", required = false) String agenteId) {
        if (agenteId == null) return naoAgente();
        return ResponseEntity.ok(service.pendentes());
    }

    @PostMapping("/{id}/avaliacao")
    public ResponseEntity<?> avaliar(@SessionAttribute(name = "agenteId", required = false) String agenteId,
                                     @PathVariable String id, @RequestBody AvaliacaoReq r) {
        if (agenteId == null) return naoAgente();
        return ResponseEntity.ok(service.avaliar(id, agenteId, r.parecer(), r.observacao()));
    }

    @GetMapping("/aprovados")
    public ResponseEntity<?> aprovados(@SessionAttribute(name = "agenteId", required = false) String agenteId) {
        if (agenteId == null) return naoAgente();
        return ResponseEntity.ok(service.aprovados());
    }

    @PutMapping("/{id}/executar")
    public ResponseEntity<?> executar(@SessionAttribute(name = "agenteId", required = false) String agenteId,
                                    @PathVariable String id) {
        if (agenteId == null) return naoAgente();
        return ResponseEntity.ok(service.executar(id, agenteId));
    }
}