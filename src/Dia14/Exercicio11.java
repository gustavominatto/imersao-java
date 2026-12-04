package Dia14;

import java.util.Scanner;

public class Exercicio11 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero");
        int numeroDigitado = Integer.parseInt(scanner.nextLine());

        for (int i =1; i <= numeroDigitado; i++){

           int restoDivi =  numeroDigitado % i;

             if (restoDivi == 0){
                 System.out.println(i);
             }
        }
    }
}
