package Dia11;

import java.util.Scanner;

public class Exercicio11 {
    public static void main (String []args){
        Scanner scanner = new Scanner (System.in);

        System.out.println("digite a primeira palavra :");
        String palavra1 = scanner.nextLine().strip();

        System.out.println("digite a segunda palavra :");
        String palavra2 = scanner.nextLine().strip();

        boolean palavraContem = palavra1.contains (palavra2) ;
        if (palavraContem){
            System.out.println("contem");
        }else System.out.println("nao tem");

scanner.close();
    }
}
