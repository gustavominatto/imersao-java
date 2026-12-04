package Dia08;
import java.util.Scanner;

public class Exercicio12 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero : ");
        int numero = Integer.parseInt(scanner.nextLine());

        boolean numeroPar = numero % 2 == 0;
        if (numeroPar){
            System.out.println(numero +"é par");
        } else {
            System.out.println(numero+"é impar");
        }
        scanner.close();
    }
}
