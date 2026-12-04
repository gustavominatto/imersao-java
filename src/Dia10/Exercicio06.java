package Dia10;
import java.util.Scanner;

public class Exercicio06 {

    static double calcularMedia (double nota1, double nota2){
        return (nota1+nota2)/2;
    } static double calcularMedia(double nota1, double nota2, double nota3){
        return (nota1+nota2+nota3)/3;
    }

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a nota 1");
        double nota1 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite a nota 2");
        double nota2 = Double.parseDouble(scanner.nextLine());

        System.out.println("digite a nota 3");
        double nota3 = Double.parseDouble(scanner.nextLine());

        double media1 =calcularMedia(nota1, nota2);
        System.out.printf("A media das 2 notas é : %.2f%n", +media1);

        double media2 =calcularMedia(nota1,nota2,nota3);
        System.out.printf("A media das 3 notas é : %.2f%n", +media2);

        scanner.close();

    }

}
