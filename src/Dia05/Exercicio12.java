package Dia05;
import java.util.Scanner;

    public class Exercicio12 {
        public static void main (String[]args){
            Scanner scanner = new Scanner(System.in);

            System.out.println("digite um numero");
            double numero = Double.parseDouble(scanner.nextLine());

            System.out.println("A raiz quadrada é " + Math.sqrt(numero) + "\no quadrado dele é " + numero * numero);

            scanner.close();

        }
}
