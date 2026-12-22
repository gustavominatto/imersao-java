package ExerciciosFixacao.POO.Vetores;

import java.util.Scanner;

public class Pensionato {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.println("quantas pessoas vao se hospedar :");
        n = scanner.nextInt();

        String [] nomes = new String[10];
        String [] email = new String[10];
        int [] quarto = new int [10];

        for (int i=0; i<n; i++ ) {
                System.out.println("Pessoa " + (i + 1));
                System.out.println("nome :");
                String nome = scanner.next();
                System.out.println("email :");
                String emailHospede = scanner.next();
                System.out.println("numero do quarto :");
                quarto[i] = scanner.nextInt();

            if (nomes[quarto[i]] == null) {
                nomes [quarto[i]] = nome;
                email[quarto[i]] = emailHospede;
            }
        }

        for (int i=0; i<10; i++ ) {
        if (nomes[i] != null){
            System.out.println(i +": "+nomes[i] +", "+ email[i]);

            }

        }
            scanner.close();

    }
}
