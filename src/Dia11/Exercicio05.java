package Dia11;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu cep");
        String lerCep = scanner.nextLine();

        String cep = lerCep.replace("-", "");

        System.out.println(cep);

        scanner.close();
    }
}