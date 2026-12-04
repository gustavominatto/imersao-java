package Dia09;
import java.util.Scanner;

public class Exercicio12 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem vindo a lanchonete, escolhe seu produto a baixo");
        System.out.println("1 - X-Burguer\n"+"2 - X-Salada\n"+"3 - Cachorro-quente\n"+"4 - Batata-frita\n"+"5 - Refrigerante");
        int codigoProduto = Integer.parseInt(scanner.nextLine());
        String nomeProduto;

        nomeProduto = switch (codigoProduto){

            case 1 -> "X-Burguer é R$18,80";
            case 2 -> "X-Salada é R$22,20";
            case 3 -> "Cachorro-quente é R$15,50";
            case 4 -> "Batata-frita é R$12,20";
            case 5 -> "Refrigerante é R$6,60";
            default -> "Produto não existe";
        };
        scanner.close();
        System.out.println("voce escolheu "+nomeProduto);
    }
}
