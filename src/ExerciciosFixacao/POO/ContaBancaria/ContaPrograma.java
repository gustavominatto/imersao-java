package ExerciciosFixacao.POO.ContaBancaria;

import java.util.Scanner;

public class ContaPrograma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Numero da conta :");
        int numeroConta = Integer.parseInt(scanner.nextLine());

        System.out.println("\nNome titular da conta");
        String titular = scanner.nextLine();

        System.out.println("\nDeseja depositar um saldo inicial ? (S/N) :");
        String depositoInicial = scanner.nextLine();

        Conta conta;
        if (depositoInicial.equalsIgnoreCase("S")){
            System.out.println("\nDigite o saldo inicial :");
          double  saldo = Double.parseDouble(scanner.nextLine());
            conta = new Conta(numeroConta, titular, saldo);
        }  else conta = new Conta(numeroConta, titular);

        System.out.println("\n"+conta.toString()+"\n");

        System.out.println("Digite um valor para Deposito: ");
       double saldoD = Double.parseDouble(scanner.nextLine());
        conta.depositar(saldoD);

        System.out.println("\n"+conta.toString()+"\n");

        System.out.println("Digite um valor para Saque");
        double saldoS = Double.parseDouble(scanner.nextLine());
        conta.saque(saldoS);

        System.out.println("\n"+conta.toString());

    }
}
