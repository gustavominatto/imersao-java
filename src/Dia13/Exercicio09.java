package Dia13;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = 0;
        int numero = 0;
        int soma = 0;
        double media = 0;
        boolean usuario = true;


        while (usuario) {
            {
                System.out.println("Digite a nota");
                numero = Integer.parseInt(scanner.nextLine());
            }
            if (numero < 0) {
                usuario = false;
            } else {
                soma += numero;
                quantidade++;
            }
        }
        media = (double) soma / quantidade;
        System.out.println(media);
    }
}