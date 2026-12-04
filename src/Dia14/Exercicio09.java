package Dia14;

import java.util.List;

public class Exercicio09 {
    public static void main(String[] args) {
        List<Double> precos = List.of(10.0, 20.0, 30.0, 40.00);

        for (int i = 0; i < precos.size(); i++) {
            double preco = precos.get(i);
            double desconto = preco *0.90;
            System.out.printf("Preço original: R$"+preco);
            System.out.printf(" Preço com desconto: R$"+desconto);
            System.out.println();
        }
    }
}