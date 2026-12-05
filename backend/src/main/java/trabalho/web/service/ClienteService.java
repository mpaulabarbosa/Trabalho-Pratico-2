package trabalho.web.service;

import trabalho.web.model.Cliente;
import trabalho.web.model.VinculoEmpregaticio;
import trabalho.web.repository.ClienteRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(Cliente cliente) {
        if (vazio(cliente.getSenhaHash())) {
            throw new IllegalArgumentException("A senha é obrigatória.");
        }
        validarDados(cliente, null);
        validarVinculos(cliente.getVinculosEmpregaticios());
        cliente.setId(null);
        cliente.setPerfil("CLIENTE");
        cliente.setSenhaHash(encoder.encode(cliente.getSenhaHash()));
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> login(String email, String senha) {
        return Optional.ofNullable(clienteRepository.findFirstByEmail(email))
                .filter(c -> "CLIENTE".equals(c.getPerfil()))
                .filter(c -> senha != null && encoder.matches(senha, c.getSenhaHash()));
    }

    public Optional<Cliente> buscar(String id) {
        return clienteRepository.findById(id);
    }

    public Optional<Cliente> atualizarDados(String id, Cliente dados) {
        return buscar(id).map(c -> {
            validarDados(dados, id);
            c.setNome(dados.getNome());
            c.setEmail(dados.getEmail());
            c.setCpf(dados.getCpf());
            c.setRg(dados.getRg());
            c.setEndereco(dados.getEndereco());
            c.setProfissao(dados.getProfissao());
            if (!vazio(dados.getSenhaHash())) { // só troca se digitar uma nova
                c.setSenhaHash(encoder.encode(dados.getSenhaHash()));
            }
            return clienteRepository.save(c);
        });
    }

    public Optional<Cliente> atualizarVinculos(String id, List<VinculoEmpregaticio> vinculos) {
        validarVinculos(vinculos);
        return buscar(id).map(c -> {
            c.setVinculosEmpregaticios(vinculos);
            return clienteRepository.save(c);
        });
    }

    public void excluir(String id) {
        clienteRepository.deleteById(id);
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    private void validarDados(Cliente c, String idAtual) {
        if (vazio(c.getNome()) || vazio(c.getEmail()) || vazio(c.getCpf())
                || vazio(c.getRg()) || vazio(c.getEndereco()) || vazio(c.getProfissao())) {
            throw new IllegalArgumentException("Preencha todos os dados.");
        }
        Cliente mesmoEmail = clienteRepository.findFirstByEmail(c.getEmail());
        if (mesmoEmail != null && !mesmoEmail.getId().equals(idAtual)) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }
        Cliente mesmoCpf = clienteRepository.findFirstByCpf(c.getCpf());
        if (mesmoCpf != null && !mesmoCpf.getId().equals(idAtual)) {
            throw new IllegalArgumentException("CPF já cadastrado.");
        }
    }

    private void validarVinculos(List<VinculoEmpregaticio> vinculos) {
        if (vinculos != null && vinculos.size() > 3) {
            throw new IllegalArgumentException("Máximo de três vínculos.");
        }
    }
}