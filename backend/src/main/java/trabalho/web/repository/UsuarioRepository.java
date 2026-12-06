package trabalho.web.repository;

import trabalho.web.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Usuario findFirstByEmail(String email);
    boolean existsByEmail(String email);
}