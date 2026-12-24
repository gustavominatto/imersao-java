package ExerciciosFixacao.POO.Matriz;

import java.util.Scanner;

public class Matriz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int m = scanner.nextInt();
        int n = scanner.nextInt();
        int mat[][] = new int[m][n];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = scanner.nextInt();

            }
        }
        int x = scanner.nextInt();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == x) {
                    System.out.println("Posição "+i+", "+j+ ":");
                    if (i > 0) {
                        System.out.println("Acima:" + mat[i - 1][j] + " ");
                    }
                    if (j > 0) {
                        System.out.println("Abaixo:" + mat[i+1][j] + " ");
                    }
                    if (i < mat.length - 1) {
                        System.out.println("Lado esquerdo:" + mat[i][j - 1] + " ");
                    }
                    if (j < mat[i].length - 1) {
                        System.out.println("Lado direito:" + mat[i][j + 1] + " ");
                    }
                }
            }
        }
        scanner.close();

    }
}
