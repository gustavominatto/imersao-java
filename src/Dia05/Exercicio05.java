package Dia05;
import java.util.Scanner;

public class Exercicio05 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("qual valor em R$ você quer converter para dolar $ ?");
        double valor = Double.parseDouble(scanner.nextLine());

        System.out.println("Qual a cotação atual do Dolar $ ?");
        double dolar = Double.parseDouble(scanner.nextLine());

        System.out.printf("O valor convertido para Dolar  é : $%.2f%n", + valor/dolar);

        scanner.close();
    }
}
