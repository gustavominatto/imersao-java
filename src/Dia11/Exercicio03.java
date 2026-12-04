package Dia11;

import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu nome completo :");
        String nomeCompleto = scanner.nextLine();

        String[] partes =nomeCompleto.split (" ");

        String sobrenomeUltimo = partes[partes.length - 1];

        System.out.println("seu sobrenome é "+ sobrenomeUltimo);

        scanner.close();
    }
}
