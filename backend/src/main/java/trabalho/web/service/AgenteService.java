package trabalho.web.service;

import trabalho.web.model.Agente;
import trabalho.web.model.Usuario;
import trabalho.web.repository.AgenteRepository;
import trabalho.web.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AgenteService {
    private final UsuarioRepository usuarios;
    private final AgenteRepository agentes;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AgenteService(UsuarioRepository usuarios, AgenteRepository agentes) {
        this.usuarios = usuarios;
        this.agentes = agentes;
    }

    public Agente cadastrar(Agente a) {
        if (vazio(a.getNome()) || vazio(a.getEmail()) || vazio(a.getCnpj())
                || vazio(a.getEndereco()) || a.getTipo() == null) {
            throw new IllegalArgumentException("Preencha todos os dados.");
        }
        if (vazio(a.getSenhaHash())) throw new IllegalArgumentException("A senha é obrigatória.");
        if (usuarios.existsByEmail(a.getEmail())) throw new IllegalArgumentException("E-mail já cadastrado.");
        if (agentes.existsByCnpj(a.getCnpj())) throw new IllegalArgumentException("CNPJ já cadastrado.");
        a.setId(null);
        a.setPerfil("AGENTE");
        a.setSenhaHash(encoder.encode(a.getSenhaHash()));
        return agentes.save(a);
    }

    public Optional<Agente> login(String email, String senha) {
        return Optional.ofNullable(usuarios.findFirstByEmail(email))
                .filter(u -> u instanceof Agente)
                .map(u -> (Agente) u)
                .filter(a -> senha != null && encoder.matches(senha, a.getSenhaHash()));
    }

    public Optional<Agente> buscar(String id) {
        return usuarios.findById(id).filter(u -> u instanceof Agente).map(u -> (Agente) u);
    }

    private boolean vazio(String s) { return s == null || s.isBlank(); }

    public Optional<Agente> atualizar(String id, Agente d) {
        return buscar(id).map(a -> {
            if (vazio(d.getNome()) || vazio(d.getEmail()) || vazio(d.getCnpj())
                    || vazio(d.getEndereco()) || d.getTipo() == null) {
                throw new IllegalArgumentException("Preencha todos os dados.");
            }
            Usuario mesmoEmail = usuarios.findFirstByEmail(d.getEmail());
            if (mesmoEmail != null && !mesmoEmail.getId().equals(id)) {
                throw new IllegalArgumentException("E-mail já cadastrado.");
            }
            Agente mesmoCnpj = agentes.findFirstByCnpj(d.getCnpj());
            if (mesmoCnpj != null && !mesmoCnpj.getId().equals(id)) {
                throw new IllegalArgumentException("CNPJ já cadastrado.");
            }
            a.setNome(d.getNome());
            a.setEmail(d.getEmail());
            a.setCnpj(d.getCnpj());
            a.setEndereco(d.getEndereco());
            a.setTipo(d.getTipo());
            if (!vazio(d.getSenhaHash())) a.setSenhaHash(encoder.encode(d.getSenhaHash()));
            return agentes.save(a);
        });
    }

    public void excluir(String id) { agentes.deleteById(id); }
}