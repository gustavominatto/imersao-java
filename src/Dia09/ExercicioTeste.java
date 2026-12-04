package Dia09;
import java.util.Scanner;

public class ExercicioTeste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem-vindo a nossa loja, logo abaixo você pode visualizar nosso catálogo");
        System.out.println(" Codigo | Produto | Preço unitário");
        System.out.println("   1    | Teclado |    R$120,00   ");
        System.out.println("   2    | Mouse   |    R$80,00    ");
        System.out.println("   3    | Headset |    R$250,00   ");
        System.out.println("   4    | Monitor |    R$900,00   ");
        System.out.println("Digite o código do produto desejado : ");
        int codigoProduto = Integer.parseInt(scanner.nextLine().strip());

        if (codigoProduto <= 0 || codigoProduto >= 5) {
            System.out.println("Não corresponde a nenhum produto da loja");
            System.out.println("Programa foi encerrado ");
            scanner.close();
            return;
        }

        System.out.println("Qual a quantidade desejada desse produto ? : ");
        int qtdProduto = Integer.parseInt(scanner.nextLine().strip());

        String nomeProduto = "";
        double precoProduto = 0;

        switch (codigoProduto) {
            case 1 -> {
                nomeProduto = "Teclado";
                precoProduto = 120.00;
            }
            case 2 -> {
                nomeProduto = "Mouse";
                precoProduto = 80.00;
            }
            case 3 -> {
                nomeProduto = "Headset";
                precoProduto = 250.00;
            }
            case 4 -> {
                nomeProduto = "Monitor";
                precoProduto = 900.00;
            }
        }

        if (qtdProduto <= 0) {
            System.out.println("Não tem a quantidade minima de '1' Produto,");
            System.out.println("Programa foi encerrado ");
            scanner.close();
            return;
        } else {
            double subtotal = qtdProduto * precoProduto;

            double valorDesconto =0;
            double valorFinal = subtotal;
            int porcentagemDesconto =0;
            {
                if (subtotal < 200) {
                     porcentagemDesconto = 0;
                } else if (subtotal >= 200 && subtotal < 500) {
                    valorDesconto = subtotal *0.05;
                    valorFinal = subtotal - valorDesconto;
                     porcentagemDesconto = 5;
                } else {
                    valorDesconto = subtotal * 0.10;
                    valorFinal = subtotal - valorDesconto;
                     porcentagemDesconto = 10;
                }
            }
            System.out.println("===RESUMO DA COMPRA===");
            System.out.println("Produto : " + nomeProduto);
            System.out.println("Quantidade : " + qtdProduto);
            System.out.printf("Subtotal : R$%.2f%n", + subtotal);
            System.out.println("Desconto aplicado : "+ porcentagemDesconto +"%");
            System.out.printf("Valor do desconto: R$%.2f%n", + valorDesconto);
            System.out.printf("Total a pagar: R$%.2f%n", + valorFinal);
        }
        scanner.close();
    }
}
