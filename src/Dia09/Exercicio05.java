package Dia09;
import java.util.Scanner;

public class Exercicio05 {
    public static  void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite uma nota de A a E : ");
        String notaLetra = scanner.nextLine().strip().toUpperCase();

        switch (notaLetra){
            case "A" -> System.out.println("Nota 90 a 100");
            case "B" -> System.out.println("Nota 80 a 89");
            case "C" -> System.out.println("Nota 70 a 79");
            case "D" -> System.out.println("Nota 60 a 69");
            case "E" -> System.out.println("Nota 0 a 59");
            default -> System.out.println("Esta nota não existe, tente novamente");
        }
        scanner.close();
    }
}