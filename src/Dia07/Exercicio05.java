package Dia07;
import java.util.Scanner;

public class Exercicio05 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o 1ª numero ");
        int numero1 = Integer.parseInt(scanner.nextLine());

        System.out.println("digite o 2º numero ");
        int numero2 = Integer.parseInt(scanner.nextLine());

        boolean resultado = numero1 >0 && numero2 >0;
        System.out.println(resultado);

        scanner.close();
    }
}
