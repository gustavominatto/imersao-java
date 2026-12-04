package Dia14;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = 5;
        double nota=0;
        double soma=0 ;
        double media ;

        for (int i = 0; i <= 4; i++) {
            System.out.println("Digite a nota");
            nota = Integer.parseInt(scanner.nextLine());
            soma += nota;
        }
        media = soma / quantidade;
        System.out.println(soma);
        System.out.println(media);
    }
}


