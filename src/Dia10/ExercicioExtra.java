package Dia10;
import java.util.Scanner;

public class ExercicioExtra {

    //verifica qual o preço pelo scanner
    static double preco() {
        Scanner scanner = new Scanner(System.in);
        double preco = Double.parseDouble(scanner.nextLine());
        return preco;
    }
//calcula os descontos, podendo chamar na main
    static double calcularSubtotal(double preco, double qtdComprada) {
        return preco * qtdComprada;
    }

//caculando o desconto do produto
    static double calcularDesconto(double subtotal) {
        double desconto = 0;

        if (subtotal < 200) {
            desconto = 0;
        } else if (subtotal <= 500) {
            desconto = subtotal * 0.05;
        }
        if (subtotal > 500) {
            desconto = subtotal * 0.10;
        }
        return desconto;
    }

        //apresentar o subtotal, total do produto
        static void apresentarResumo (double valorFinal, double desconto, double subtotal){
            System.out.println("Subtotal R$"+subtotal);
            System.out.println("Desconto de R$"+desconto);
            System.out.println("o valor final é R$"+valorFinal);
        }

    //Principal, onde vai apresentar a quem mexer no programa
        public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

            System.out.println("digite o preco");
            double precoRecebido = preco();

            System.out.println("Digite a quantidade de produtos: ");
            int qtdComprada = Integer.parseInt(scanner.nextLine());

          double subtotal = calcularSubtotal (precoRecebido,qtdComprada);
          //desconto é variavel nova, ai chamou o cacular desconto la de cima e dentro do () usou o subtotal para verificar o desconto
            double desconto = calcularDesconto(subtotal);
            //valorfinal da compra descontando o desconto, subtotal é o valor da qtdproduto*preco, e desconto é o calcularSubtotal,chamando o subtotal para ver quanto tem de desconto
            double valorFinal = subtotal - desconto;
            apresentarResumo(valorFinal,desconto,subtotal);

scanner.close();
        }
    }



