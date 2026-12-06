package trabalho.web.repository;

import trabalho.web.model.Automovel;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface AutomovelRepository extends MongoRepository<Automovel, String> {
    boolean existsByPlaca(String placa);
    Optional<Automovel> findFirstByPlaca(String placa);
}