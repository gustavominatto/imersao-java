package Dia05;
import java.util.Scanner;

public class Exercicio04 {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a primeira nota");
        double nota1 = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite a segunda nota");
        double nota2 = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite a terceira nota");
        double nota3 = Double.parseDouble(scanner.nextLine());

        System.out.println("A media das 3 notas é: " + (nota1+nota2+nota3) /3);
        scanner.close();
    }

}
