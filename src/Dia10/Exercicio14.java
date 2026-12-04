package Dia10;
import java.util.Scanner;

public class Exercicio14 {

    static double calcularCustoViagem(double distancia, double consumoCarro, double precoCombustivel) {
     return  distancia/consumoCarro *(precoCombustivel);
    }

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a distância da viagem : ");
        double distancia = Double.parseDouble(scanner.nextLine().strip());

        System.out.println("Qual o consumo km/L do carro ? :");
        double consumoCarro = Double.parseDouble(scanner.nextLine().strip());

        System.out.println("Qual o preço do combustivel :");
        double precoCombustivel = Double.parseDouble(scanner.nextLine().strip());

        double custoTotal = calcularCustoViagem (distancia, consumoCarro, precoCombustivel);
        System.out.printf("O custa da viagem é R$%.2f%n",+custoTotal);
        scanner.close();
    }
}
