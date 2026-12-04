package Dia11;

import java.util.Scanner;

public class Exercicio12 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um texto :");
        String texto = scanner.nextLine();


String primeira = texto.substring(0,1);
String ultima = texto.substring(texto.length()-1);;
        System.out.println(primeira+" "+ultima);
    }
}
