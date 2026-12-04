package Dia06;
import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[]args) {
        Scanner scanner = new Scanner(System.in);

        double total = 0;
        int contador = 0;

        System.out.println("nota 1 ");
        double nota1 = Double.parseDouble(scanner.nextLine());
        total += nota1;
        contador++;

        System.out.println("nota 2");
        double nota2 = Double.parseDouble(scanner.nextLine());
        total += nota2;
        contador++;

        System.out.println("nota 3");
        double nota3 = Double.parseDouble(scanner.nextLine());
        total += nota3;
        contador++;

        System.out.println("nota 4");
        double nota4 = Double.parseDouble(scanner.nextLine());
        total += nota4;
        contador++;

        System.out.printf("%.2f",total / contador);
        scanner.close();
    }
}
