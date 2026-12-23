package ExerciciosFixacao.POO.Fixacao;

import java.util.Scanner;

public class ConversaoPrograma {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cotação :");
        double cotacaoDolar = Double.parseDouble(scanner.nextLine());

        System.out.println("Valor para conversão :");
        double valorConverte = Double.parseDouble(scanner.nextLine());

      double c =  Conversao.dolarConvertido( cotacaoDolar,valorConverte);

        System.out.println("Dolar convertido com taxa de 6% já aplicada");
        System.out.printf("%.2f%n$:", c);
    }
}
