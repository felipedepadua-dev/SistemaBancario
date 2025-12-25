import java.util.Scanner;

public class SistemaBancario {
    static void main(String[] args) {
        String nome = "Felipe";
        String tipoConta = "Corrente";
        double saldo = 1500;
        int opcao = 0;

        System.out.println("**********************************************");
        System.out.println("Nome do Cliente: " + nome);
        System.out.println("Tipo de Conta: " + tipoConta);
        System.out.println(String.format("Saldo atual: R$ %.2f",saldo));
        System.out.println("**********************************************");

        String menu = """
                *** Digite a opção desejada ***
                1- Consultar Saldo
                2- Transferir Valor
                3- Depositar Valor
                4- Sair
                """;

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1) {
                System.out.println(String.format("Saldo atual: R$ %.2f",saldo));
            } else if (opcao == 2) {
                System.out.println("Qual o valor você deseja transferir?");
                double valor = leitura.nextDouble();

                if (valor > saldo) {
                    System.out.println("Saldo insuficiente");
                } else {
                    saldo -= valor;
                    System.out.println(String.format("Saldo atual: R$ %.2f",saldo));
                }
            } else if (opcao == 3) {
                System.out.println("Digite o valor que você deseja depositar");
                double valor = leitura.nextDouble();
                saldo += valor;
                System.out.println(String.format("Saldo atual: R$ %.2f",saldo));
            } else if (opcao != 4) {
                System.out.println("Opção inválida");
            }
        }
    }
}


