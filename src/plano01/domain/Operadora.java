package plano01.domain;

public class Operadora {
    private Plano[] planos;
    private Beneficiario[] beneficiarios;
    private Atendimento[] atendimentos;
    private int totalBeneficiarios = 0;
    private int totalAtendimentos = 0;


    //Contrutor
    public Operadora(Plano[] planos, Beneficiario[] beneficiarios, Atendimento[] atendimentos) {
        this.planos = planos;
        this.beneficiarios = beneficiarios;
        this.atendimentos = atendimentos;
    }

    public Operadora(Plano[] planos, Beneficiario[] beneficiarios, Atendimento[] atendimentos, int totalBeneficiarios, int totalAtendimentos) {
        this.planos = planos;
        this.beneficiarios = beneficiarios;
        this.atendimentos = atendimentos;
        this.totalBeneficiarios = totalBeneficiarios;
        this.totalAtendimentos = totalAtendimentos;
    }

    /*
     * Assinatura do metodo publico, validação de entrada (if), laço de repetição ignorando os espaços ainda vazios no
     * final do array, (if) para comparação se bater devolve o objeto 'Beneficiario' e encerra o metodo.
     */
    public Beneficiario buscarPorCpf(String cpf) {
        if (cpf == null) return null;
        for (int i = 0; i < totalBeneficiarios; i++) {
            if (beneficiarios[i].getCpf().equals(cpf)) return beneficiarios[i];
        }
        return null;
    }

    /*
     * Assinatura de metodo publico, verificação de capacidade (if) verifica se o numero de cadastros atuais atingiu o
     * máximo do array, verificação de duplicidade do CPF, armazenamento no array e a atualização do contador.
     */
    public void cadastrarBeneficiario(Beneficiario novo) {
        if (totalBeneficiarios >= beneficiarios.length) {
            System.out.println("Está cheio!");
            return;
        }

        if (buscarPorCpf(novo.getCpf()) != null) {
            System.out.println("CPF já está cadastrado!");
            return;
        }

        beneficiarios[totalBeneficiarios] = novo;

        totalBeneficiarios++;
    }

    /*
     * Assinatura do metodo publico, verificação de capacidade (if) verifica se o contador de atendimentos atingiu o
     * limite do array, verificação de integridade (if) garantindo que o objeto 'atendimento' não é nulo, armazena no
     * array e atualiza o contador.
     */
    public void registrarAtendimento(Atendimento atendimento) {
        if (totalAtendimentos >= atendimentos.length) {
            System.out.println("Está cheio!");
            return;
        }

        if (atendimento == null || atendimento.getBeneficiario() == null) {
            System.out.println("Atendimento não encontrado!");
            return;
        }

        atendimentos[totalAtendimentos] = atendimento;

        totalAtendimentos++;
    }

    /*
     *  verificação de lista vazia verifica se não tem nenhum cadastro, laço de repetição
     * percorre as posições do array preenchidas, imprime os dados, verifica e imprime o plano associado ao beneficiario
     */
    public void listarBeneficiarios() {
        if (totalBeneficiarios == 0) {
            System.out.println("Nenhum beneficiário cadastrado.");
            return;
        }

        for (int i = 0; i < totalBeneficiarios; i++) {
            System.out.println("Nome: " + beneficiarios[i].getNome());
            System.out.println("Idade: " + beneficiarios[i].getIdade());
            System.out.println("CPF: " + beneficiarios[i].getCpf());
            if (beneficiarios[i].getPlano() != null) {
                System.out.println("Plano: " + beneficiarios[i].getPlano().getNomePlano());
            }
            System.out.println("--------------------------------");
        }
    }

    /*
     * Assinatura do metodo publico, variavel acumuladora, um laço de repetição percorre todos os atendimentos no array,
     * filtro por CPF comparando se o CPF informado, soma da coparticipação e o retorno final.
     */
    public double calcularCoparticipacaoPorCpf(String cpf) {
        double total = 0.0;
        for (int i = 0; i < totalAtendimentos; i++) {
            if (atendimentos[i].getBeneficiario().getCpf().equals(cpf)) {
                total += atendimentos[i].calcularCoparticipacao();

            }
        }
        return total;
    }

    public int getTotalBeneficiarios() {
        return totalBeneficiarios;
    }

    public void setTotalBeneficiarios(int totalBeneficiarios) {
        this.totalBeneficiarios = totalBeneficiarios;
    }

    public int getTotalAtendimentos() {
        return totalAtendimentos;
    }

    public void setTotalAtendimentos(int totalAtendimentos) {
        this.totalAtendimentos = totalAtendimentos;
    }

    public Plano[] getPlanos() {
        return planos;
    }

    public void setPlanos(Plano[] planos) {
        this.planos = planos;
    }

    public Beneficiario[] getBeneficiarios() {
        return beneficiarios;
    }

    public void setBeneficiarios(Beneficiario[] beneficiarios) {
        this.beneficiarios = beneficiarios;
    }

    public Atendimento[] getAtendimentos() {
        return atendimentos;
    }

    public void setAtendimentos(Atendimento[] atendimentos) {
        this.atendimentos = atendimentos;
    }
}
