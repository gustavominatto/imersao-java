package Dia10;
import java.util.Scanner;

public class Exercicio12 {
    static boolean validarSenha(String senha) {

        if (senha.length() > 5) {
            return true;
        }
        return false;
    }
public static void main (String[] args){
Scanner scanner = new Scanner(System.in);

    System.out.println("digite uma senha");
    String senhaDigitada = scanner.nextLine();

    System.out.println("senha é "+validarSenha(senhaDigitada));

scanner.close();
    }
}