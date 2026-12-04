package Dia07;
import java.util.Scanner;

public class Exercicio09 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um ano");
        int ano = Integer.parseInt(scanner.nextLine());

        boolean anoBi = (ano % 4 == 0  && ano % 100 != 0 ) || ano % 400 == 0 ;

        System.out.println(anoBi);

        scanner.close();
    }
}
