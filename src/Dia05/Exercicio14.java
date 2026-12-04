package Dia05;
import java.util.Scanner;

    public class Exercicio14 {
        public static void main (String[]args){
            Scanner scanner = new Scanner (System.in);

            System.out.println("digite o preço do produto");
            double precoProduto = Double.parseDouble (scanner.nextLine());

            System.out.println("digite a quantidade do produto");
            int quantidade = Integer.parseInt(scanner.nextLine());

            System.out.println("o subtotal é R$" + quantidade * precoProduto + ". O valor total com frete de R$9,90 é R$" + ((quantidade * precoProduto) + 9.90));

            scanner.close();
        }
}
