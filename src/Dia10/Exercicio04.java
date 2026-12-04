package Dia10;
import java.util.Scanner;

public class Exercicio04 {

    static boolean ehMaiorIdade(int idade) {

        return idade >= 18;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade");
        int idadePessoa = Integer.parseInt(scanner.nextLine());


        if (ehMaiorIdade(idadePessoa)) {
            System.out.println("Maior idade");
        }
        else {
            System.out.println("menor de idade");
        }
    }
}
