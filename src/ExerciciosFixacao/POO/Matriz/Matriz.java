package ExerciciosFixacao.POO.Matriz;

import java.util.Scanner;

public class Matriz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("M");
        int m = scanner.nextInt();
        System.out.println("N");
        int n = scanner.nextInt();

        int mat[][] = new int[m][n];

        int numSelec = scanner.nextInt();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = scanner.nextInt();

            }
        }
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (numSelec == m || numSelec == n){
                    System.out.println("Acima:"+mat[i][j] + " ");
                    System.out.println("Abaixo:"+mat[i][j] + " ");
                    System.out.println("Lado esquerdo:"+mat[i][j] + " ");
                    System.out.println("Lado direito:"+mat[i][j] + " ");
                }
                System.out.print(mat[i][j] + " ");// imprime matrizes escolhidas
            }
            System.out.println();
        }

    }
}
