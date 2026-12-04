package Dia11;

import java.util.Scanner;

public class Exercicio02 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva o texto :");
        String texto = scanner.nextLine();

        System.out.println("o texto tem : "+texto.length()+" letras");

        scanner.close();

    }
}
