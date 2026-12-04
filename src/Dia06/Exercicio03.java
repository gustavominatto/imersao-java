package Dia06;
import  java.util.Scanner;

    public class Exercicio03 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        double frete = 9.90;


        System.out.println("Qual o valor da compra ? ");
        double compra = Double.parseDouble(scanner.nextLine());
        compra += 9.90;

        System.out.println("o valor da compra é"+compra);

            scanner.close();
    }
}
