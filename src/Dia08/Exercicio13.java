package Dia08;
import java.util.Scanner;

public class Exercicio13 {
    public static  void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("valor da compra : R$");
        double valor = Double.parseDouble(scanner.nextLine());
        System.out.println("deseja pagar no cartão ou dinheiro ?");
        String formaPgt = scanner.nextLine();

        double descontoDinheiro = (valor * 0.05);

        if (formaPgt.equalsIgnoreCase("cartão")){
            System.out.println("Sua compra ficou : R$"+valor);
        }else if (formaPgt.equalsIgnoreCase("dinheiro")){
            System.out.printf("o preço da sua compra é de : R$%.2f%n", + valor - descontoDinheiro );
        }else {
            System.out.println("isto não existe");
        }
        scanner.close();
    }
}
