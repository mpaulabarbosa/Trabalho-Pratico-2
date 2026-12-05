package trabalho.web.model;

import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "usuarios")
public class Cliente extends Usuario {

    private String cpf;
    private String rg;
    private String endereco;
    private String profissao;
    private List<VinculoEmpregaticio> vinculosEmpregaticios;

    public Cliente() {
        super();
        this.setPerfil("CLIENTE");
    }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getRg() { return rg; }
    public void setRg(String rg) { this.rg = rg; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = profissao; }
    public List<VinculoEmpregaticio> getVinculosEmpregaticios() { return vinculosEmpregaticios; }
    public void setVinculosEmpregaticios(List<VinculoEmpregaticio> vinculosEmpregaticios) {
        this.vinculosEmpregaticios = vinculosEmpregaticios;
    }
}