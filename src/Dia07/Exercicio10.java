package Dia07;
import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[] args){
        Scanner scanner= new Scanner(System.in);

        System.out.println("digite um texto");
        String txt1 = scanner.nextLine();

        System.out.println("digite outro texto");
        String txt2 = scanner.nextLine();

        boolean diferenca = !(txt1.equals(txt2));

        System.out.println(diferenca);

        scanner.close();
    }
}
