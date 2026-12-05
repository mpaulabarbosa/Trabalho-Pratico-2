package trabalho.web.repository;

import trabalho.web.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends MongoRepository<Cliente, String> {
    List<Cliente> findByPerfil(String perfil);
    Optional<Cliente> findByIdAndPerfil(String id, String perfil);
    Cliente findFirstByEmail(String email);
    Cliente findFirstByCpf(String cpf);
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
}