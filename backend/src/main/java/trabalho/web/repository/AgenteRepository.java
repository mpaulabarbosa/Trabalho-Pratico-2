package trabalho.web.repository;

import trabalho.web.model.Agente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgenteRepository extends MongoRepository<Agente, String> {
    boolean existsByCnpj(String cnpj);
    Agente findFirstByCnpj(String cnpj);
}