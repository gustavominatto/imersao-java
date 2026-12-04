package Dia07;
import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[]args){
        Scanner scanner = new Scanner (System.in);

        System.out.println("digite o login: ");
        String login = scanner.nextLine();

        System.out.println("digite a senha: ");
        String senha = scanner.nextLine();

        boolean resultado = login.equals("admin") && senha.equals ("1234");

        System.out.println(resultado);

        scanner.close();

    }
}
