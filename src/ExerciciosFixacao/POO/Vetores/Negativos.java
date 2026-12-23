package ExerciciosFixacao.POO.Vetores;

import java.util.Scanner;

public class Negativos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.println("quantos numeros vai digitar ? ");
        n = Integer.parseInt(scanner.nextLine());

        int[] vetor = new int[n];

        for (int i = 0; i<n ; i++ ){
            System.out.println("Digite um numero: ");
            vetor[i] = scanner.nextInt();
        }
        System.out.println("numeros negativos");

        for (int i=0; i<n; i++){
            if (vetor[i] <0){
                System.out.printf("%d\n", vetor[i]);
            }
        }
        scanner.close();
    }
}
