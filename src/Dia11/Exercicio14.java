package Dia11;

import java.util.Scanner;

public class Exercicio14 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva seu nome :");
        String nome = scanner.nextLine();

String quantidaeHifenNome = "-".repeat(nome.length());
        System.out.println(quantidaeHifenNome);

        scanner.close();
    }
}
