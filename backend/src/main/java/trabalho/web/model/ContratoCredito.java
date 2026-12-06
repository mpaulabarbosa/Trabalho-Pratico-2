package trabalho.web.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "contratos")
public record ContratoCredito(@Id String id, String pedidoId, String bancoId, Double valorFinanciado, Integer prazoMeses, SituacaoCredito situacao) {}