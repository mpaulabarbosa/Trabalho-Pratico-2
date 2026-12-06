package trabalho.web.repository;

import trabalho.web.model.AvaliacaoFinanceira;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface AvaliacaoRepository extends MongoRepository<AvaliacaoFinanceira, String> {
    Optional<AvaliacaoFinanceira> findFirstByPedidoIdOrderByDataAnaliseDesc(String pedidoId);
}