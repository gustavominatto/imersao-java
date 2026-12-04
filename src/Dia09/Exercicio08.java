package Dia09;
import java.util.Scanner;

public class Exercicio08 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja bem-vindo a loja!\n" + "Nossos produtos disponiveis são :");
        System.out.println("1 - Teclado\n" + "2 - Mouse\n" + "3 - Monitor\n" + "4 - Notebook\n" + "5 - Headset");
        System.out.println("escolha o seu:");
        int codigoProduto = Integer.parseInt(scanner.nextLine());
        String nomeProdutos;

        nomeProdutos = switch (codigoProduto) {
            case 1 -> " Teclado";
            case 2 -> " Mouse";
            case 3 -> " Monitor";
            case 4 -> " Notebook";
            case 5 -> " Headset";
            default -> " produto não existente";
        };
        System.out.println("Produto selecionado" + nomeProdutos);
        scanner.close();

    }
}
