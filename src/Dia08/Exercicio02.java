package Dia08;
import java.util.Scanner;

public class Exercicio02 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua nota de 0 a 10 ");
        double nota = Double.parseDouble(scanner.nextLine());

        if (nota <0 || nota > 10){
            System.out.println("digite a nota entre 0 e 10, obrigado!");
        }
        else if (nota >= 7){
            System.out.println("Aprovado");
        } else if (nota >= 5){
            System.out.println("Em recuperação");
        } else {
            System.out.println("Reprovado");
        }
scanner.close();

    }
}
