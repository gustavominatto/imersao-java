package Dia05;
import java.util.Scanner;

public class Exercicio11 {
    public static void main (String[]args){
        Scanner scanner = new Scanner (System.in);

        System.out.println("digite um numero");
        double numero1 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite outro numero");
        double numero2 = Double.parseDouble(scanner.nextLine());

        System.out.printf("o numero final é: %.4f", +(numero1/numero2) );

        scanner.close();
    }
}
