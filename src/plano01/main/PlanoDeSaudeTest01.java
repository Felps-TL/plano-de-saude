package plano01.main;

import plano01.domain.Atendimento;
import plano01.domain.Beneficiario;
import plano01.domain.Operadora;
import plano01.domain.Plano;

import java.util.Scanner;

public class PlanoDeSaudeTest01 {
    public static void main(String[] args) {
        /*
         * Scanner para trazer os dados digitados, instanciar Operadora, Plano, Benef e Atend.
         * Criar os tipos de plano.
         */
        Scanner sc = new Scanner(System.in);
        Operadora operadora = new Operadora(new Plano[3], new Beneficiario[50], new Atendimento[100]);
        Plano basico = new Plano("Básico", 180.0, 30.0);
        Plano intermediario = new Plano("Intermediário", 300.0, 20.0);
        Plano avancado = new Plano("Avançado", 550.0, 10.0);

        int opcao = -1; // variavel da opção

        // Laço de repetição menu e escolhas
        while (opcao != 0) {
            System.out.println("=========== PLANO DE SAÚDE ===========");
            System.out.println("1. Cadastrar beneficiário");
            System.out.println("2. Registrar atendimento");
            System.out.println("3. Listar beneficiários");
            System.out.println("4. Coparticipação de um beneficiário");
            System.out.println("0. Sair");
            System.out.println("======================================");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Digite o CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Digite a idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.println("-----------------------------------------------------------------");
                    System.out.println("Escolha o plano desejado de acordo com o número correspondente: ");
                    System.out.println("1. Plano Básico");
                    System.out.println("2. Plano Intermediário");
                    System.out.println("3. Plano Avançado");
                    System.out.println("-----------------------------------------------------------------");
                    int plano = sc.nextInt();
                    sc.nextLine();

                    Plano planoEscolhido = null;

                    switch (plano) {
                        case 1:
                            System.out.println("-----------------------------------------------------------------");
                            planoEscolhido = basico;
                            System.out.println("Plano Básico escolhido!");
                            System.out.println("Mensalidade no valor de: R$" + planoEscolhido.getMensalidade());
                            System.out.println("-----------------------------------------------------------------");
                            break;

                        case 2:
                            System.out.println("-----------------------------------------------------------------");
                            planoEscolhido = intermediario;
                            System.out.println("Plano Intermediário escolhido!");
                            System.out.println("Mensalidade no valor de: R$" + planoEscolhido.getMensalidade());
                            System.out.println("-----------------------------------------------------------------");
                            break;

                        case 3:
                            System.out.println("-----------------------------------------------------------------");
                            planoEscolhido = avancado;
                            System.out.println("Plano Avançado escolhido!");
                            System.out.println("Mensalidade no valor de: R$" + planoEscolhido.getMensalidade());
                            System.out.println("-----------------------------------------------------------------");
                            break;

                        default:
                            System.out.println("-----------------------------------------------------------------");
                            System.out.println("Opção de plano inválida!");
                            System.out.println("-----------------------------------------------------------------");
                            break;
                    }

                    if (planoEscolhido != null) {
                        //System.out.println("Mensalidade no valor de: R$" + planoEscolhido.getMensalidade());
                        Beneficiario novo = new Beneficiario(nome, cpf, idade, planoEscolhido);
                        operadora.cadastrarBeneficiario(novo);
                    }
                    break;

                case 2:
                    System.out.println("Digite o CPF do beneficiário: ");
                    String cpfAtendimento = sc.nextLine();
                    Beneficiario ben = operadora.buscarPorCpf(cpfAtendimento);

                    if (ben == null) {
                        System.out.println("Beneficiário não encontrado!");
                        break;
                    }

                    System.out.println("Qual o tipo de atendimento: ");
                    String tipo = sc.nextLine();
                    System.out.println("Digite o valor do atendimento: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();

                    Atendimento novoAtendimento = new Atendimento(ben, tipo, valor);
                    operadora.registrarAtendimento(novoAtendimento);
                    System.out.println("O valor da coparticipação é de: R$" + novoAtendimento.calcularCoparticipacao());
                    break;

                case 3:
                    operadora.listarBeneficiarios();
                    break;

                case 4:
                    System.out.println("Digite o CPF do beneficiário: ");
                    String cpfConsulta = sc.nextLine();
                    double totalCoparticipacao = operadora.calcularCoparticipacaoPorCpf(cpfConsulta);
                    System.out.println("O valor total de coparticipação é de: R$" + totalCoparticipacao);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }
}