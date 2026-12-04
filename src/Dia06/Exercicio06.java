package Dia06;
import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu salário");
        double salario = Double.parseDouble(scanner.nextLine());
        salario *= 1.10;
        salario *=1.10;

        System.out.printf("salario agora é %.2f", +salario);


        scanner.close();
    }
}
