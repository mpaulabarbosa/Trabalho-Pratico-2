package trabalho.web.repository;

import trabalho.web.model.PedidoAluguel;
import trabalho.web.model.StatusPedido;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PedidoRepository extends MongoRepository<PedidoAluguel, String> {
    List<PedidoAluguel> findByClienteIdOrderByDataCriacaoDesc(String clienteId);
    List<PedidoAluguel> findByStatusOrderByDataCriacaoAsc(StatusPedido status);
    List<PedidoAluguel> findByStatusInOrderByDataCriacaoDesc(java.util.List<StatusPedido> status);
    boolean existsByAutomovelIdAndStatusIn(String automovelId, java.util.List<StatusPedido> status);
}