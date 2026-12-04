package Dia08;
import java.util.Scanner;

public class Exercicio09 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero : ");
        double n1 = Double.parseDouble(scanner.nextLine());
        System.out.println("digite outro numero");
        double n2 = Double.parseDouble(scanner.nextLine());

        if (n1 < n2 ){
            System.out.println(n1 + " é menor que " + n2);
        } else if (n1 == n2) {
            System.out.println("são iguais " + n1 +"="+n2);
        } else {
            System.out.println(n2 + " é menor que " + n1);
        }
        scanner.close();
    }
}
