package Dia11;

import java.util.Scanner;

public class Exercicio08 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu texto :");
        String texto = scanner.nextLine();

        String trocaIfen = texto.replace(" ", "-");

        System.out.println(trocaIfen);

        scanner.close();
    }
}
