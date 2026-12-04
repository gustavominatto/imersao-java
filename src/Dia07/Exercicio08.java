package Dia07;
import java.util.Scanner;

public class Exercicio08 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite uma nota");
        double numero = Double.parseDouble(scanner.nextLine());

        boolean resultado = (numero >=0 && numero <=10);

        System.out.println(resultado);

        scanner.close();
    }
}
