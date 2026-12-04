package Dia06;
import java.util.Scanner;

public class Exercicio05 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        int estoque = 50;
        System.out.println(estoque);

        estoque -= 12;
        System.out.println(estoque);

        estoque -= 8;
        System.out.println(estoque);

        scanner.close();
    }
}
