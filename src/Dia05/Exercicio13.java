package Dia05;
import java.util.Scanner;

public class Exercicio13 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite a quantidade de segundo desejada");
        int segundos = Integer.parseInt(scanner.nextLine());

        System.out.println("total de minutos :" + (segundos/60) +" quantidade de segundos restantes é :" + (segundos%60) );
        scanner.close();
    }
}
