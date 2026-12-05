package trabalho.web.model;

public class VinculoEmpregaticio {

    private String entidadeEmpregadora;
    private Double rendimento;

    public VinculoEmpregaticio() {}

    public VinculoEmpregaticio(String entidadeEmpregadora, Double rendimento) {
        this.entidadeEmpregadora = entidadeEmpregadora;
        this.rendimento = rendimento;
    }

    public String getEntidadeEmpregadora() { return entidadeEmpregadora; }
    public void setEntidadeEmpregadora(String entidadeEmpregadora) { this.entidadeEmpregadora = entidadeEmpregadora; }
    public Double getRendimento() { return rendimento; }
    public void setRendimento(Double rendimento) { this.rendimento = rendimento; }
}