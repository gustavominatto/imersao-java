package Dia09;
import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero de 1 a 7");
        int diaSemana = Integer.parseInt(scanner.nextLine().strip().toUpperCase());

        switch (diaSemana){
            case 1,7 -> System.out.println("final de semana");
            case 2,3,4,5,6 -> System.out.println("dia de semana");
            default -> System.out.println("este numero não condiz com dia da semana");
        }
        scanner.close();
    }
}
