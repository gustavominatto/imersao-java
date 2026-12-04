package Dia11;

import java.util.Scanner;

public class Exercicio07 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a data :");
        String data = scanner.nextLine();

        String [] partes = data.split("/");

        System.out.println("dia: "+ partes[0]);
        System.out.println("mês: "+ partes[1]);
        System.out.println("ano: "+partes[2]);

        scanner.close();
    }
}
