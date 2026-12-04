package Dia09;
import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("escolha uma avaliação de 1 a 5, sendo : ");
        System.out.println("1 - Péssimo");
        System.out.println("2 - Ruim");
        System.out.println("3 - Consideravel");
        System.out.println("4 - Muito Bom");
        System.out.println("5 - Excelente");
        int avaliacao = Integer.parseInt(scanner.nextLine().strip());

        switch (avaliacao){
            case 1 -> System.out.println("Você avaliou em Péssimo");
            case 2 -> System.out.println("Você avaliou em Ruim");
            case 3 -> System.out.println("Você avaliou em Consideravel");
            case 4 -> System.out.println("Você avaliou em Muito Bom");
            case 5 -> System.out.println("Você avaliou em Excelente");
            default -> System.out.println("o número não corresponde a nenhuma avaliação !");
        }
        scanner.close();
    }
}
