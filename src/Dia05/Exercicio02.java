package Dia05;
import java.util.Scanner;

public class Exercicio02 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a base do retângulo:");
        int base = Integer.parseInt(scanner.nextLine());

        System.out.println("Digite a altura dele:");
        int altura = Integer.parseInt(scanner.nextLine());

        System.out.println("A área do retângulo é de"+(base * altura));
        scanner.close();
    }
}
