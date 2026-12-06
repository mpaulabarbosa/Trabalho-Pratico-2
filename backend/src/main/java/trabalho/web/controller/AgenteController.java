package trabalho.web.controller;

import trabalho.web.model.Agente;
import trabalho.web.service.AgenteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agentes")
public class AgenteController {

    private static final String SESSAO = "agenteId";
    private final AgenteService service;

    public AgenteController(AgenteService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Agente> cadastrar(@RequestBody Agente agente) {
        return ResponseEntity.status(201).body(service.cadastrar(agente));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Agente dados, HttpServletRequest request) {
        var agente = service.login(dados.getEmail(), dados.getSenhaHash());
        if (agente.isEmpty()) return ResponseEntity.status(401).body("E-mail ou senha inválidos.");
        request.getSession();
        request.changeSessionId();
        request.getSession().setAttribute(SESSAO, agente.get().getId());
        return ResponseEntity.ok(agente.get());
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public ResponseEntity<?> consultar(@SessionAttribute(name = SESSAO, required = false) String id) {
        if (id == null) return ResponseEntity.status(401).build();
        return ResponseEntity.of(service.buscar(id));
    }

    @PutMapping("/me")
    public ResponseEntity<?> atualizar(@SessionAttribute(name = SESSAO, required = false) String id,
                                    @RequestBody Agente dados) {
        if (id == null) return ResponseEntity.status(401).body("Faça login novamente.");
        return ResponseEntity.of(service.atualizar(id, dados));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> excluir(@SessionAttribute(name = SESSAO, required = false) String id,
                                        HttpSession session) {
        if (id == null) return ResponseEntity.status(401).build();
        service.excluir(id);
        session.invalidate();
        return ResponseEntity.noContent().build();
    }
}