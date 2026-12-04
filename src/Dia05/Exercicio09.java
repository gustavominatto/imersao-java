package Dia05;
import java.util.Scanner;

    public class Exercicio09 {
        public static void main (String[] args){
            Scanner scanner = new Scanner(System.in);

            System.out.println("Qual a distância da viagem ? ");
            Double distancia = Double.parseDouble(scanner.nextLine());

            System.out.println("Quanto km/l o carro faz ? ");
            Double litro = Double.parseDouble(scanner.nextLine());

            System.out.println("Qual o preço do Litro do combustivel ? ");
            Double precoLitro = Double.parseDouble(scanner.nextLine());

            System.out.printf("O valor do combustivel será de : R$%.2f", + (distancia/litro) * precoLitro);

            scanner.close();
        }
}
