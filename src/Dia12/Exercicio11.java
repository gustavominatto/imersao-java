package Dia12;

import java.util.ArrayList;
import java.util.List;

public class Exercicio11 {
    public static void main(String[] args) {

        List<Double> nota = new ArrayList<>(List.of(1.0, 3.0, 1.0, 9.7, 10.0, 8.2));

        int contador = 0;
        double soma = 0;

        for (double numeros : nota) {
            soma += numeros;
        }

        double media = soma / nota.size();
        System.out.printf("media é:%.2f%n", +media);

        for (double acima : nota)
            if (acima > media) {
                contador++;
                System.out.println("acima da média :" + acima);
            }
        System.out.println("Quantidade acima da média :" + contador);
    }
}