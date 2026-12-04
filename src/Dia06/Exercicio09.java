package Dia06;
import java.util.Scanner;

public class Exercicio09 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero");
        double numero = Double.parseDouble(scanner.nextLine());

        numero *= 2 ;
        System.out.println(numero);

        scanner.close();
    }
}
