package Dia09;
import java.util.Scanner;

public class Exercicio04 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o nome da fruta desejada : ");
        String fruta = scanner.nextLine().strip().toLowerCase();

        switch (fruta){
            case "banana" -> System.out.println(" Banana R$ 5,90kg");
            case "morango" -> System.out.println(" Morango R$ 10,99kg");
            case "maçã","maca", "maça", "macã"-> System.out.println(" Maçã R$ 7,99kg");
            case "uva" -> System.out.println(" Uva R$ 12,90kg");
            default -> System.out.println("Fruta não cadastrada");
        }
scanner.close();
    }
}
