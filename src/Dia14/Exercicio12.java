package Dia14;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero para verificar se é primo :");
        int numero = Integer.parseInt(scanner.nextLine());

        int contador=0;

        for (int i =1; i <=numero; i++){

            if ( numero % i ==0) {
                contador++;
            }
        }
        if (contador ==2){
            System.out.println("ele é primo");
        }else System.out.println("não é primo");
    }
}
