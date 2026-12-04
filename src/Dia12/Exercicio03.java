package Dia12;

import java.util.Scanner;
import java.util.List;

public class Exercicio03 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        List<String> nomes = List.of("Gustavo", "Matheus","João");

        System.out.println("digite o nome :");
        String nomeLista = scanner.nextLine().strip();

        if (nomes.contains(nomeLista)){
            System.out.println("Está na lista");
        }else System.out.println("não consta");
scanner.close();
    }
}
