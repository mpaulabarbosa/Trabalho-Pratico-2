package trabalho.web.repository;

import trabalho.web.model.ContratoCredito;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface ContratoRepository extends MongoRepository<ContratoCredito, String> {
    Optional<ContratoCredito> findFirstByPedidoId(String pedidoId);
}