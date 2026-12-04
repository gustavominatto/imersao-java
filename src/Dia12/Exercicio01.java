package Dia12;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        List <String> lista = new ArrayList<>();

        System.out.println("digite 3 produtos :");
        lista.add(scanner.nextLine());
        lista.add(scanner.nextLine());
        lista.add(scanner.nextLine());

        System.out.println("Lista dos 3 produtos");
        for (int i = 0; i<lista.size(); i++){
            System.out.println((i+1) +"-"+lista.get(i));
        }
    scanner.close();
    }
}
