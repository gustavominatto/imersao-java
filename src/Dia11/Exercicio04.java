package Dia11;

import java.util.Scanner;

public class Exercicio04 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a frase desejada :");
        String frase = scanner.nextLine();

        String [] partes = frase.split(" ") ;
        System.out.println("a frase tem "+partes.length+" palavras");
    }
}
