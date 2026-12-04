package Dia08;
import java.util.Scanner;

public class Exercicio10 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("nome do produto : ");
        String nomeProduto = scanner.nextLine();
        System.out.println("qual a quantidade em seu estoque : ");
        int quantidadeEstoque = Integer.parseInt(scanner.nextLine());

        if (quantidadeEstoque <10 ){
            System.out.println(nomeProduto+ ", está com estoque baixo, quantidade:" + quantidadeEstoque + " unidades");
        }else {
            System.out.println(nomeProduto + ", está com estoque normal, quantidade :" + quantidadeEstoque + " unidades");
        }
        scanner.close();
    }
}
