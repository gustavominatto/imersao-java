package Dia07;
import java.util.Scanner;

public class Exercicio12 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu email");
        String email = scanner.nextLine();

        boolean lerGmail = !(email.equals("teste"));
        boolean tamanho = (email.length()>5);
        System.out.println(lerGmail && tamanho);

        scanner.close();
    }
}
