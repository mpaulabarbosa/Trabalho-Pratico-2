package trabalho.web.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Agente extends Usuario {
    private String cnpj;
    private String endereco;
    private TipoAgente tipo;

    public Agente() { 
        super(); 
        setPerfil("AGENTE"); 
    }

    public String getCnpj() { 
        return cnpj; 
    }
    public void setCnpj(String cnpj) { 
        this.cnpj = cnpj; 
    }
    public String getEndereco() { 
        return endereco; 
    }
    public void setEndereco(String endereco) { 
        this.endereco = endereco; 
    }
    public TipoAgente getTipo() { 
        return tipo; 
    }
    public void setTipo(TipoAgente tipo) { 
        this.tipo = tipo; 
    }
}