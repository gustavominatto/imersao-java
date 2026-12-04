package Dia10;
import java.util.Scanner;

public class Exercicio07 {
    static double calcularDobro(double dobro) {
        return (dobro*2);
    }
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o 1ª");
        double numero1 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite o 2º");
        double numero2 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite o 3º");
        double numero3 = Double.parseDouble(scanner.nextLine());

        double resultado1 = calcularDobro(numero1);
        System.out.printf("o valor dobrado do 1º é : %.2f%n",+resultado1);

        double resultado2 = calcularDobro(numero2);
        System.out.printf("o valor dobrado do 2º é : %.2f%n",+resultado2);

        double resultado3 = calcularDobro(numero3);
        System.out.printf("O valor dobrado do 3º é : %.2f%n",+resultado3);

        scanner.close();
    }
}
