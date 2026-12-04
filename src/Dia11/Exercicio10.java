package Dia11;

import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o numero de telefone com DDD (00)12345-6789 :");
        String numero = scanner.nextLine();

        String numeroTelefone = numero.replace(" ","").replace( "(", "").replace(")", "").replace("-", "");
        System.out.println(numeroTelefone);

        scanner.close();
    }
}
