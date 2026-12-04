package Dia08;
import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade ");
        int idade = Integer.parseInt(scanner.nextLine());

        if (idade >= 16){
            System.out.println("pode votar");
        } else {
            System.out.println("não pode votar");
        }
        scanner.close();
    }
}
