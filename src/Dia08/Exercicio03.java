package Dia08;
import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um ano");
        int ano = Integer.parseInt(scanner.nextLine());


        boolean anoB = (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
        if (anoB){
            System.out.println("é bissexto");
        } else {
                System.out.println("não é bissexto");
        }
    }
}
