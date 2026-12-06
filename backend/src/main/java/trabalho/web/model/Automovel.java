package trabalho.web.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "automoveis")
public record Automovel(@Id String id, String marca, String modelo, Integer ano, String placa, String matricula, String proprietarioId) {
    
}