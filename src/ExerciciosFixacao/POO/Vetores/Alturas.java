package ExerciciosFixacao.POO.Vetores;

import java.util.Scanner;

public class Alturas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.println("quantidade que vai digitar: ");
        n = scanner.nextInt();

        String[] nomes = new String[n];
        int [] idades = new int[n];
        double[] alturas = new double[n];

        for (int i =0; i<n; i++){
            System.out.println("Dados da " +(i+1)+"a pessoa");
            System.out.println("nome: ");
             nomes[i] = scanner.next();
            System.out.println("idade: ");
             idades[i] = scanner.nextInt();
            System.out.println("Altura: ");
            alturas[i] = scanner.nextDouble();
        }
        double soma=0.0;
        for (int i =0; i<n; i++){
            soma = soma + alturas[i];
        }
        double mediaAlturas = soma/n;

        System.out.println();
        System.out.printf("Altura média: %.2f%n", mediaAlturas);

        int conta =0;
        for (int i =0; i<n; i++) {
        if (idades[i] <16 ){
            conta = conta+1;
            }
        }
        double porcentagem = conta * 100.0 / n;

        System.out.printf("Pessoa com menos de 16 anos: %.1f%%%n",porcentagem);

        for (int i =0; i<n; i++) {
            if (idades[i] <16 ) {
                System.out.println(nomes[i]);
            }
        }

    }
}
