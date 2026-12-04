package Dia10;
import java.util.Scanner;

public class Exercicio08 {
    static String apresentarBoasVindas(String nome) {
        return ("Bem vindo, " + nome + "! Esperamos que goste de nossa empresa!");
    }

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome");
        String nomeRecebido = scanner.nextLine();

        String nomeS = apresentarBoasVindas(nomeRecebido);
        System.out.println(nomeS);

        scanner.close();
    }
}
