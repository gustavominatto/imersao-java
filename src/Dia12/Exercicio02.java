package Dia12;

import java.util.List;

public class Exercicio02 {
    public static void main (String[] args){

        List<Double> numero = List.of(10.0,21.0);

        double soma =0;
        for (double numeros:numero){
            soma += numeros;
        }
        System.out.println("media é: "+soma / numero.size());
    }
}
