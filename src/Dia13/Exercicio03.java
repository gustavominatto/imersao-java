package Dia13;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args){
Scanner scanner = new Scanner(System.in);

        boolean usuario = true;
        double soma = 0.0;

        System.out.println("digite um numero");
        double numeroDigitado = Double.parseDouble(scanner.nextLine().strip());

        while (usuario){
            if (numeroDigitado != 0){
                System.out.println("Digite outro numero: ");
                soma += numeroDigitado ;
                numeroDigitado = Double.parseDouble(scanner.nextLine());

            } if (numeroDigitado == 0) {
                System.out.println("soma "+soma);
                System.out.println("programa encerrado!");
                usuario = false;
            }
            scanner.close();
        }
    }
}
