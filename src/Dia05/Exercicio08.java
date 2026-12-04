package Dia05;
import java.util.Scanner;

    public class Exercicio08 {
        public static void main(String[] args){
            Scanner scanner = new Scanner (System.in);

            System.out.println("Digite um numero para divisão por 2");
            double numero = Double.parseDouble(scanner.nextLine());

            System.out.printf("o restante é %.2f", + (numero%2));

            scanner.close();
        }
}
