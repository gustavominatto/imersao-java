package Dia13;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int soma = 0;
        int contador = 1;
        int numero = 0;

        System.out.println("digite numero");
        numero = Integer.parseInt(scanner.nextLine());
        
        while (contador <= numero) {
            soma += contador;
            contador++;
        }
        System.out.println(soma);
        scanner.close();
    }

}