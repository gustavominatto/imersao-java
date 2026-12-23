package ExerciciosFixacao.POO.Vetores.Pensionato;

import java.util.Scanner;

public class Pensionato {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        PensionatoEntidades [] vetor = new PensionatoEntidades[10];

        System.out.println("quantas pessoas vao se hospedar :");
        int n = scanner.nextInt();

        for (int i=1; i<=n; i++ ) {
            System.out.println();
            System.out.println("Aluguel #" + i + ":");
            System.out.println("nome :");
            scanner.nextLine();
            String nome = scanner.nextLine();
            System.out.println("email :");
            String email = scanner.next();
            System.out.println("numero do quarto :");
           int quartoNumero = scanner.nextInt();

           vetor[quartoNumero] = new PensionatoEntidades(nome,email);
        }
        System.out.println();
        System.out.println("Quartos ocupados");

        for (int i=0; i<10; i++ ) {
            if (vetor[i] != null)
                System.out.println(i+": "+vetor[i]);

        }
            scanner.close();

    }
}
