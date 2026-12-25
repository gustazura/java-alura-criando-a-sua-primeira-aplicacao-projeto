import java.util.Scanner;

public class Desafio {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome = "Márcio Mourão";
        String tipoConta = "Corrente";
        double saldo = 2500.00;
        int opcaoEscolhida = 0;
        String menu = """
                \n*** DIGITE SUA OPÇÃO ***
                1- consultar saldo
                2- receber valor
                3- transferir valor
                4- sair
                """;

        System.out.println("***************************");
        System.out.println("DADOS INICIAIS DO CLIENTE:");
        System.out.println("\nNome: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo inicial: " + saldo);
        System.out.println("\n***************************");

        while (opcaoEscolhida != 4) {
            System.out.println(menu);
            opcaoEscolhida = scanner.nextInt();

            if (opcaoEscolhida == 1) {
                System.out.println("Seu saldo atual é: " + saldo);
            } else if (opcaoEscolhida == 2) {
                System.out.println("Digite o valor à receber: ");
                double valorReceber = scanner.nextDouble();
                saldo += valorReceber;
                System.out.println("Valor Recebido! Seu saldo atual é de " + saldo);
            } else if (opcaoEscolhida == 3) {
                System.out.println("Digite o valor à ser transferido: ");
                double valorTransferido = scanner.nextDouble();

                if (valorTransferido < saldo) {
                    saldo -= valorTransferido;
                    System.out.println("Valor Transferido! seu saldo atual é de " + saldo);
                } else {
                    System.out.println("O valor é maior que o saldo disponível!");
                }
            } else if (opcaoEscolhida == 4){
                System.out.println("Você escolheu sair! Até logo :)");
                break;
            }
        }

    }
}
