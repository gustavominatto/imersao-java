package Dia12;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Exercicio14 {
    public static void main (String[] args) {
Scanner scanner = new Scanner(System.in);

        System.out.println("digite uma frase");
        String frase = scanner.nextLine();

        String[] palavras = frase.split(" ");
        System.out.println("QTD palavras "+palavras.length);
            }
}
