package Dia08;
import java.util.Scanner;

public class Exercicio04 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a sua idade ");
    int idade = Integer.parseInt(scanner.nextLine());

        System.out.println("digite seu peso ");
        double peso = Double.parseDouble(scanner.nextLine());

        boolean permitido = (idade >=18 && idade <=65 ) && peso >= 50;

        if (permitido )  {
            System.out.println("você pode doar sangue");
        } else {
            System.out.println("você não pode doar, ");
        }
        scanner.close();
    }
}
