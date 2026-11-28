
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Colaborador> colaboradores = new ArrayList<>();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n================================");
            System.out.println(" SISTEMA DE FOLHA DE PAGAMENTO");
            System.out.println("================================");
            System.out.println("1 - Cadastrar colaborador padrão");
            System.out.println("2 - Cadastrar colaborador comissionado");
            System.out.println("3 - Cadastrar colaborador de produção");
            System.out.println("4 - Listar colaboradores");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {

                case 1:
                    cadastrarPadrao();
                    break;

                case 2:
                    cadastrarComissionado();
                    break;

                case 3:
                    cadastrarProducao();
                    break;

                case 4:
                    listarColaboradores();
                    break;

                case 5:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }

    public static void cadastrarPadrao() {

        System.out.println("\nCadastro de Colaborador Padrão");

        System.out.print("Matrícula: ");
        int matricula = Integer.parseInt(sc.nextLine());

        System.out.print("Nome completo: ");
        String nome = sc.nextLine();

        colaboradores.add(new ColaboradorPadrao(matricula, nome));

        System.out.println("Colaborador cadastrado com sucesso!");
    }

    public static void cadastrarComissionado() {

        System.out.println("\nCadastro de Colaborador Comissionado");

        System.out.print("Matrícula: ");
        int matricula = Integer.parseInt(sc.nextLine());

        System.out.print("Nome completo: ");
        String nome = sc.nextLine();

        System.out.print("Valor total das vendas: ");
        double vendas = Double.parseDouble(
                sc.nextLine().replace(",", "."));

        System.out.print("Percentual de comissão: ");
        double percentual = Double.parseDouble(
                sc.nextLine().replace(",", "."));

        colaboradores.add(new ColaboradorComissionado(
                matricula, nome, vendas, percentual));

        System.out.println("Colaborador cadastrado com sucesso!");
    }

    public static void cadastrarProducao() {

        System.out.println("\nCadastro de Colaborador de Produção");

        System.out.print("Matrícula: ");
        int matricula = Integer.parseInt(sc.nextLine());

        System.out.print("Nome completo: ");
        String nome = sc.nextLine();

        System.out.print("Quantidade de peças produzidas: ");
        int quantidade = Integer.parseInt(sc.nextLine());

        System.out.print("Valor por peça: ");
        double valor = Double.parseDouble(
                sc.nextLine().replace(",", "."));

        colaboradores.add(new ColaboradorProducao(
                matricula, nome, quantidade, valor));

        System.out.println("Colaborador cadastrado com sucesso!");
    }

    public static void listarColaboradores() {

        System.out.println("\n===== COLABORADORES CADASTRADOS =====");

        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        for (Colaborador colaborador : colaboradores) {
            System.out.println("\n--------------------------------");
            colaborador.exibirDados();
            System.out.println("--------------------------------");
        }
    }
}
