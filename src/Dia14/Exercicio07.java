package Dia14;

import java.util.Scanner;

public class Exercicio07 {
public static void main (String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("digite o tamanho que deseja o quadrado");
    int tamanho = Integer.parseInt(scanner.nextLine());

        for (int linha = 1; linha <= tamanho; linha++) {
            for (int coluna = 1; coluna <= tamanho; coluna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
