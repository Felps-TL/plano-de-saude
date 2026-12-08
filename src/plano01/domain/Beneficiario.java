package plano01.domain;

public class Beneficiario {
    private String nome;
    private String cpf;
    private int idade;
    private Plano plano;

    //Construtor
    public Beneficiario(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    //Construtor Sobrecarregado
    public Beneficiario(String nome, String cpf, int idade, Plano plano) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.plano = plano;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
//