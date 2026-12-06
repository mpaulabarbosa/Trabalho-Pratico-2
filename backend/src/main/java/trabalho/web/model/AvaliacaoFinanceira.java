package trabalho.web.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "avaliacoes")
public record AvaliacaoFinanceira(@Id String id, String pedidoId, String agenteId, LocalDateTime dataAnalise, Parecer parecer, String observacao) {}