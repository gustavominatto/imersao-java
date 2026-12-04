package Dia05;
import java.util.Scanner;

    public class Exercicio07 {
        public static void main (String[] args){
            Scanner scanner = new Scanner(System.in);
        System.out.println("Qual seu peso ?");
        double peso = Double.parseDouble(scanner.nextLine());

        System.out.println("Qual sua altura ex:1.80 :");
        double altura = Double.parseDouble(scanner.nextLine());

        System.out.printf("o seu  IMC é: %.2f", + peso /(altura*altura));

        scanner.close();
        }
}
