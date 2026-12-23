package ExerciciosFixacao.POO.Vetores;

import java.util.Scanner;

public class Soma_Vetor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.println("quantos numeros você vai digitar ? ");
        n = Integer.parseInt(scanner.nextLine());

        double[] vetor = new double[n];

        for (int i = 0; i<vetor.length; i++){
            System.out.println("Digite um numero");
            vetor[i] = Double.parseDouble(scanner.nextLine());
        }
        double soma = 0.0;
        for (int i = 0; i<n; i++){
            soma += vetor[i];
            System.out.printf("%.2f%n",vetor[i] );
        }
        double media = soma/n;
        System.out.printf("Soma %.2f%n ", soma);
        System.out.printf("média %.2f%n ",media);

    }
}
