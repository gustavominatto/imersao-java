package Dia11;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio09 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um nome :");
        String nome = scanner.nextLine();

       String nomeFormatado = nome.substring(0,1). toUpperCase();
       String nomeFormatado1 = nome.substring(1).toLowerCase();

        System.out.println(nomeFormatado+nomeFormatado1);

        scanner.close();
    }
}
