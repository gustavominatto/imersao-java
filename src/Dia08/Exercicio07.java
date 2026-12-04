package Dia08;
import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o tamanho do lado 1 : ");
        double lado1 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite o tamanho do lado 2 : ");
        double lado2 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite o tamanho do lado 3 : ");
        double lado3 = Double.parseDouble(scanner.nextLine());

        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            System.out.println("é triangulo");
        } else {
            System.out.println("não é triângulo");
        }
        scanner.close();
    }
}