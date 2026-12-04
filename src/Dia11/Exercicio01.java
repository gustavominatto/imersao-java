package Dia11;

import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um texto");
        String txt = scanner.nextLine();

        System.out.println("Maiusculo:"+txt.toUpperCase());
        System.out.println("Minusculo:"+txt.toLowerCase());

        scanner.close();
    }
}
