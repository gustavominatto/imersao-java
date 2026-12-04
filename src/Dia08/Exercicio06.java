package Dia08;
import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu salário : R$");
        double salario = Double.parseDouble(scanner.nextLine());

        double desconto = 0;
        
        if (salario <= 2000 ){
           desconto = salario * 0.0;
        } else if (salario <= 5000) {
            desconto = salario * 0.10;
        } else if (salario >5000) {
            desconto = salario * 0.20;
        }

        System.out.printf("Desconto R$ %.2f%n",  desconto);
        System.out.printf("total R$ %.2f%n", salario - desconto);

        scanner.close();
    }
}
