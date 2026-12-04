package Dia13;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean sistema = true;
        double preco ;
        int contador = 0;
        double soma = 0;

        while (sistema) {
            {       System.out.println("Digite o preco do produto");
            preco = Double.parseDouble(scanner.nextLine());
        }
        if (preco == 0) {
            sistema = false;
        } else {
            soma += preco;
            contador++;
        }
    }
        System.out.println("qtd produtos "+contador);
        System.out.println((double)soma);
        scanner.close();
    }
}
