package Dia06;
import java.util.Scanner;

    public class Exercicio04 {
        public static void main (String[] args){
            Scanner scanner = new Scanner(System.in);



            System.out.println("digite o primeiro preço");
            double preco1 = Double.parseDouble(scanner.nextLine());
            double total = preco1;

            System.out.println("digite o segundo preço");
            double preco2 = Double.parseDouble(scanner.nextLine());
            total += preco2;

            System.out.println("digite o terceiro preço");
            double preco3 = Double.parseDouble(scanner.nextLine());
            total += preco3;
            System.out.println("o valor total é" + total);

            scanner.close();
        }
}
