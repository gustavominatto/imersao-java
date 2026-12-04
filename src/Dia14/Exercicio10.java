package Dia14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> pares = new ArrayList<>();

        for (int i = 0; i <= 9; i++) {
            System.out.println("digite o numero");
            int numero = Integer.parseInt(scanner.nextLine());

            if (numero % 2 == 0) {
                pares.add(numero);
            }
        }
        System.out.println("são pares "+pares);

    }
}