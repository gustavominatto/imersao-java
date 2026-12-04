package Dia14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);



        System.out.println("digite uma frase: ");
        String frase = scanner.nextLine();
        int contador=0;

        for (int i =0; i < frase.length(); i++){
            char letra =Character.toUpperCase( frase.charAt(i));

            if (letra == 'A'||letra == 'E'||letra == 'I'|| letra =='O'||letra =='U') {
                contador++;
            }
        }
        System.out.println(contador);
    }
}
