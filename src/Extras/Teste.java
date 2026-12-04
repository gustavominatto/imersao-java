package Extras;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Teste {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite numero");
        int numero = Integer.parseInt(scanner.nextLine());

        while (numero <=0){
            System.out.println("finalizado");
           
        }
    }
}
