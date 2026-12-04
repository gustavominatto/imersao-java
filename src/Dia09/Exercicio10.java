package Dia09;
import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero de 1 a 4 : ");
        int estacaoAno = Integer.parseInt(scanner.nextLine().strip());

        switch (estacaoAno){
            case 1 -> System.out.println("Verão");
            case 2 -> System.out.println("Outono");
            case 3 -> System.out.println("Inverno");
            case 4 -> System.out.println("Primavera");
            default -> System.out.println("Não existe");
        }
        scanner.close();
    }
}
