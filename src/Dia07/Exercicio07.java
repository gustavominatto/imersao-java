package Dia07;
import java.util.Scanner;

public class Exercicio07 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade : ");
        int idade = Integer.parseInt(scanner.nextLine());

        boolean menorIdade = true;
        boolean idadeMenor = ! (idade  >=18 ) ;

        System.out.println(idadeMenor);

        scanner.close();
    }
}
