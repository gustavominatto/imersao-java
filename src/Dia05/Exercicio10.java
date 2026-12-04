package Dia05;
import java.util.Scanner;

    public class Exercicio10 {
        public static void main (String[]args){
            Scanner scanner = new Scanner(System.in);

            System.out.println("Qual o seu salário atual ? R$");
            double salario = Double.parseDouble(scanner.nextLine());

            System.out.printf("Seu salário aumentou em 15%%, e agora é R$ %.2f", + (salario*0.15) + salario );

            scanner.close();
        }
}
