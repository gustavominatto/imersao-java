package Dia08;
import java.util.Scanner;

public class Exercicio05 {
    public static void main (String[]args){
        Scanner scanner = new Scanner( (System.in));

        System.out.println("digite um numero de 1 a 7 para visualizar qual dia da semana é: ");
        int diaSemana = Integer.parseInt(scanner.nextLine());

        if (diaSemana == 1){
            System.out.println("Domingo");
        }  else if (diaSemana == 2) {
            System.out.println("Segunda-Feira");
        } else if (diaSemana == 3) {
            System.out.println("Terça-Feira");
        } else if (diaSemana == 4) {
            System.out.println("Quarta-Feira");
        } else if (diaSemana == 5) {
            System.out.println("Quinta-Feira");
        } else if (diaSemana == 6) {
            System.out.println("Sexta-Feira");
        } else if (diaSemana == 7) {
            System.out.println("Sabado");
        }else {
            System.out.println("Este dia não existe");
        }
        scanner.close();

    }
}
