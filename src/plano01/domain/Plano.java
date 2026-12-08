package plano01.domain;

public class Plano {
    private String nomePlano;
    private double mensalidade;
    private double percentualCoparticipacao;

    //Construtor
    public Plano(String nomePlano, double mensalidade, double percentualCoparticipacao) {
        this.nomePlano = nomePlano;
        this.mensalidade = mensalidade;
        this.percentualCoparticipacao = percentualCoparticipacao;
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public void setNomePlano(String nomePlano) {
        this.nomePlano = nomePlano;
    }

    public double getMensalidade() {
        return mensalidade;
    }

    public void setMensalidade(double mensalidade) {
        this.mensalidade = mensalidade;
    }

    public double getPercentualCoparticipacao() {
        return percentualCoparticipacao;
    }

    public void setPercentualCoparticipacao(double percentualCoparticipacao) {
        this.percentualCoparticipacao = percentualCoparticipacao;
    }
}
