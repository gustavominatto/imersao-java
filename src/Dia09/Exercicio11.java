package Dia09;
import java.util.Scanner;

public class Exercicio11 {
    public static void main (String[]args){
        Scanner scanner = new Scanner( (System.in));

        System.out.println("digite um numero de 1 a 7 para visualizar qual dia da semana é: ");
        int diaSemana = Integer.parseInt(scanner.nextLine().strip());

        switch (diaSemana){
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda-feira");
            case 3 -> System.out.println("Terça-feira");
            case 4 -> System.out.println("Quarta-feira");
            case 5 -> System.out.println("Quinta-feira");
            case 6 -> System.out.println("Sexta-feira");
            case 7 -> System.out.println("Sabado");
            default -> System.out.println("dia não existente");
        }
        scanner.close();
    }
}
