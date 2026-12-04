package Dia13;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int numero;
        int contador = 0;

        System.out.println("digite um numero");
        numero = Integer.parseInt(scanner.nextLine());

        if (numero ==0){
            contador =1;
        }
        while (numero !=0){
              numero = numero / 10;
                contador++;
        }
        System.out.println("qtd de digitos "+contador);
        scanner.close();
    }
}





