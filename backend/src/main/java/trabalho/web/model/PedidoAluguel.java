package trabalho.web.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "pedidos")
public class PedidoAluguel {

    @Id private String id;

    private String clienteId;
    private String automovelId;
    private String agenteId;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalDateTime dataCriacao;
    private StatusPedido status;

    public String getId() { 
        return id; 
    }
    public void setId(String id) { 
        this.id = id; 
    }
    public String getClienteId() { 
        return clienteId; 
    }
    public void setClienteId(String clienteId) { 
        this.clienteId = clienteId; 
    }
    public String getAutomovelId() { 
        return automovelId; 
    }
    public void setAutomovelId(String automovelId) { 
        this.automovelId = automovelId; 
    }
    public String getAgenteId() { 
        return agenteId; 
    }
    public void setAgenteId(String agenteId) { 
        this.agenteId = agenteId; 
    }
    public LocalDate getDataInicio() { 
        return dataInicio; 
    }
    public void setDataInicio(LocalDate dataInicio) { 
        this.dataInicio = dataInicio; 
    }
    public LocalDate getDataFim() { 
        return dataFim; 
    }
    public void setDataFim(LocalDate dataFim) { 
        this.dataFim = dataFim; 
    }
    public LocalDateTime getDataCriacao() { 
        return dataCriacao; 
    }
    public void setDataCriacao(LocalDateTime dataCriacao) { 
        this.dataCriacao = dataCriacao; 
    }
    public StatusPedido getStatus() { 
        return status; 
    }
    public void setStatus(StatusPedido status) { 
        this.status = status; 
    }
}