package Dia11;

import java.util.Scanner;

public class Exercicio06 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu usuário : ");
        String lerUsuario = scanner.nextLine();

if (lerUsuario.length () >=5 && !lerUsuario.contains(" ")){
    System.out.println("aprovado");
}else System.out.println("reprovado");

scanner.close();
    }
}
