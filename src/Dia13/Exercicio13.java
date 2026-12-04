package Dia13;

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        boolean menu = true;
        do {
            System.out.println("""
                    ----------Menu----------
                    1 - Cadastro
                    2 - Login
                    3 - Esqueceu senha
                    0 - Sair
                    """);


            System.out.println("Escolha uma opção :");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> System.out.println("Cadastro acessado");
                case 2 -> System.out.println("Login acessado");
                case 3 -> System.out.println("Aba de recuperação de senha acessada");
                case 0 -> {
                    menu = false;
                    System.out.println("encerrado");
                }
                default -> System.out.println("opção inválida");
            }
        }
        while (menu) ;
        scanner.close();
    }
}

