package Dia12;

import java.util.List;

public class Exercicio07 {
    public static void main (String[] args){

        List <Integer> numeros = List.of(1,5,7,10,15,22,24,89);
int contador = 0 ;

        for (int acima10 : numeros){
        if (acima10 > 10) {
            contador++;
            }
        }
        System.out.println(contador);
    }
}
