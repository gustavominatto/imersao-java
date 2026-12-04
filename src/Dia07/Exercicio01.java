package Dia07;
import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade:");
        int idade = Integer.parseInt(scanner.nextLine());

        boolean dentroDaIdade = idade >=18 ;

        System.out.println("sua idade está na faixa:" + dentroDaIdade);
    }
}
