package trabalho.web.controller;

import trabalho.web.model.SituacaoCredito;
import trabalho.web.service.ContratoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contratos")
public class ContratoController {

    public record ContratoReq(String pedidoId, Double valorFinanciado, Integer prazoMeses) {}
    public record SituacaoReq(SituacaoCredito situacao) {}

    private final ContratoService service;

    public ContratoController(ContratoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> criar(@SessionAttribute(name = "agenteId", required = false) String agenteId,
                                   @RequestBody ContratoReq r) {
        if (agenteId == null) return ResponseEntity.status(401).body("Entre como agente.");
        return ResponseEntity.status(201).body(
                service.criar(agenteId, r.pedidoId(), r.valorFinanciado(), r.prazoMeses()));
    }

    @PutMapping("/{id}/situacao")
    public ResponseEntity<?> situacao(@SessionAttribute(name = "agenteId", required = false) String agenteId,
                                      @PathVariable String id, @RequestBody SituacaoReq r) {
        if (agenteId == null) return ResponseEntity.status(401).body("Entre como agente.");
        return ResponseEntity.ok(service.atualizarSituacao(agenteId, id, r.situacao()));
    }
}