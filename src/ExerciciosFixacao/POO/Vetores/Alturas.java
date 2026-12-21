package ExerciciosFixacao.POO.Vetores.Alturas;

import java.util.Scanner;

public class AlturasPrograma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.println("quantidade que vai digitar: ");
        n = scanner.nextInt();

        String[] nomes = new String[n];
        int [] idades = new int[n];
        double[] alturas = new double[n];

        for (int i =0; i<n; i++){
            System.out.println("Dados da " +i+1+"a pessoa");
            System.out.println("nome: ");
             nomes[i] = scanner.nextLine();
            System.out.println("idade: ");
             idades[i] = Integer.parseInt(scanner.nextLine());
            System.out.println("Altura: ");
            alturas[i] = Double.parseDouble(scanner.nextLine());
        }

        double soma=0.0;

        for (int i =0; i<n; i++){
            soma = soma + alturas[i];
        }
        double mediaAlturas = soma/n;

        System.out.println("Altura média: "+mediaAlturas);
        
    }
}
