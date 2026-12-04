package Dia10;
import java.util.Scanner;

public class Exercicio05 {

    static double cacularParcela(double valorTotal, int numeroParcelas){
        return valorTotal / numeroParcelas;
    }

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da compra : ");
        double valorTotal = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite o numero de parcelas que deseja fazer : ");
       int numeroParcelas = Integer.parseInt(scanner.nextLine().strip());

        double valorPorParcela = cacularParcela(valorTotal,numeroParcelas);
        System.out.printf("O valor da parcela é : R$%.2f%n", +valorPorParcela);

        scanner.close();

    }
}
