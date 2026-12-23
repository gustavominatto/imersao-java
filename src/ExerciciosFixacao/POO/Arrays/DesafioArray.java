package ExerciciosFixacao.POO.Arrays;

import java.util.Scanner;

public class DesafioArray {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a quantidade de notas que deseja informar: ");
        int quantidadeNotas = Integer.parseInt(scanner.nextLine());

        double soma = 0;
        double[] notas = new double[quantidadeNotas];
        for (int i = 0; i < quantidadeNotas; i++) {
            System.out.println("digite a nota " + i + " :");
            double notaDigitada = Double.parseDouble(scanner.nextLine());
            notas[i] = notaDigitada;
        }
        for (double nota : notas) {
            soma += nota;
        }
        System.out.println("Média: " + soma/quantidadeNotas);
        scanner.close();
    }
}
