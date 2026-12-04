package Dia07;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("digite um numero");
        int numero = Integer.parseInt(scanner.nextLine());

        boolean numerodiv = numero % 2 == 0 ;

        System.out.println(numerodiv);
        scanner.close();
    }
}