package trabalho.web.controller;

import trabalho.web.model.Cliente;
import trabalho.web.model.VinculoEmpregaticio;
import trabalho.web.service.ClienteService; // ajuste se o pacote for outro
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private static final String SESSAO = "clienteId";
    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> erro(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(201).body(service.cadastrar(cliente));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Cliente dados, HttpServletRequest request) {
        var cliente = service.login(dados.getEmail(), dados.getSenhaHash());
        if (cliente.isEmpty()) {
            return ResponseEntity.status(401).body("E-mail ou senha inválidos.");
        }
        request.getSession();
        request.changeSessionId();
        request.getSession().setAttribute(SESSAO, cliente.get().getId());
        return ResponseEntity.ok(cliente.get());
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
                                       @RequestBody Cliente dados) {
        if (id == null) return ResponseEntity.status(401).body("Faça login novamente.");
        return ResponseEntity.of(service.atualizarDados(id, dados));
    }

    @PutMapping("/me/vinculos")
    public ResponseEntity<?> vinculos(@SessionAttribute(name = SESSAO, required = false) String id,
                                      @RequestBody List<VinculoEmpregaticio> vinculos) {
        if (id == null) return ResponseEntity.status(401).body("Faça login novamente.");
        return ResponseEntity.of(service.atualizarVinculos(id, vinculos));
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