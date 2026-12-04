package Dia05;
import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero:");
        int numero1 = Integer.parseInt(scanner.nextLine());

        System.out.println("Digite o segundo numero:");
        int numero2 = Integer.parseInt(scanner.nextLine());

        System.out.println("A soma deles é " +( numero1 + numero2));

            scanner.close();

    }
}
