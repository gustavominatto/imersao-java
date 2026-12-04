package Dia07;
import java.util.Scanner;

public class Exercicio11 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade :");
        int idade = Integer.parseInt(scanner.nextLine());

        System.out.println("digite seu peso :");
        double peso = Double.parseDouble(scanner.nextLine());

            boolean podeDoar = (idade >= 18 && idade <=65 ) && peso >= 50.0;
            System.out.println(podeDoar);


        scanner.close();
    }
}
