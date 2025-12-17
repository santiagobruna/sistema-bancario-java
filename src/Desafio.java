import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String nome = "Bruna Santiago";
        String tipoDeConta = "Conta Corrente";
        double saldo = 20000;
        int opcoes = 0;

        System.out.println("*****************************");
        System.out.println("\nNome do Cliente: " + nome);
        System.out.println("Tipo de Conta: " + tipoDeConta);
        System.out.println("Saldo: " + saldo);
        System.out.println("\n*****************************");

        while  (opcoes  != 4) {
            System.out.println("""
                    \nOperações
                    1 - Consultar saldo
                    2 - Receber valor
                    3 - Transferir valor
                    4 - Sair
                    """);
            System.out.print("Digite a opção desejada: ");
            opcoes = leitor.nextInt();

            switch(opcoes) {
                case 1:
                    System.out.println("Saldo atual: " + saldo);
                    break;
                case 2:
                    System.out.println("Informe o valor a receber: ");
                    double valorRecebido = leitor.nextDouble();
                    saldo += valorRecebido;
                    System.out.println("Saldo atual: " + saldo);
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja transferir: ");
                    double valorTransferido = leitor.nextDouble();
                    if(valorTransferido <= saldo) {
                        saldo -= valorTransferido;
                        System.out.println("Transferência realizada com sucesso!");
                        System.out.println("Saldo atual: " + saldo);
                    }else {
                        System.out.println("Saldo insuficiente para realizar a transferência.");
                    }
                    break;
                case 4:
                    System.out.println("Encerrando a aplicação...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
