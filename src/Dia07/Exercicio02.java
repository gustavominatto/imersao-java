package Dia07;
import java.util.Scanner;

public class Exercicio02 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o nome aqui:");
        String nome = scanner.nextLine();

        boolean admin = nome.equalsIgnoreCase("admin");

        System.out.println("o nome é " + admin);

        scanner.close();



    }
}
