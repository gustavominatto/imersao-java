package Dia08;
import java.util.Scanner;

public class Exercicio08 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a temperatura : ");
        double temp = Double.parseDouble(scanner.nextLine());

        if (temp < 15.0 ){
            System.out.println("Frio");
        } else if (temp >=15.0 && temp <=25.0 ) {
            System.out.println("Ameno");
        }else {
            System.out.println("Quente");
        }
        scanner.close();
    }
}
