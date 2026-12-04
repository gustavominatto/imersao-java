package Dia10;
import java.util.Scanner;

public class Exercicio02 {

    static double converterCelsius (double celsius){
        return celsius * 1.8 + 32;
    }
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os Celsius que deseja converter : ");
        double celsius = Double.parseDouble(scanner.nextLine());

        double fahrenheit = converterCelsius(celsius);

        System.out.println("A conversão ficou "+fahrenheit+" Fahrenheit");

        scanner.close();
    }
}
