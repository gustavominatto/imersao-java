package Dia05;
import java.util.Scanner;

    public class Exercicio06 {
        public static void main (String[]args){
            Scanner scanner = new Scanner(System.in);

            System.out.println("qual o valor da compra ?");
            double valor = Double.parseDouble(scanner.nextLine());

            System.out.println("em quantas vezes vai parcelar ?");
            int parcela = Integer.parseInt(scanner.nextLine());

            System.out.printf("o valor da sua parcela ficou R$ %.2f%n", + (valor/parcela));

                scanner.close();
        }
}
