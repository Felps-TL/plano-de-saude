package plano01.domain;

public class Atendimento {
    private Beneficiario beneficiario;
    private String tipo;
    private double valor;

    //Construtor
    public Atendimento(Beneficiario beneficiario, String tipo, double valor) {
        this.beneficiario = beneficiario;
        this.tipo = tipo;
        this.valor = valor;
    }

    /*
     * Assinatura do metodo publico, busca do percentual navega ate o plano do benef para pegar a taxa de
     * coparticipação, calculo da porcentagem com base na informação do plano e o retorno;
     */
    public double calcularCoparticipacao() {
        if (this.beneficiario == null || this.beneficiario.getPlano() == null) return 0.0;
        double percentual = getBeneficiario().getPlano().getPercentualCoparticipacao();
        double resultado = (valor * percentual) / 100.0;
        return resultado;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
//