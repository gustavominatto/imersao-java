package Dia12;

import java.util.List;

public class Exercicio04 {
    public static void main (String[] args){

        List<Integer> numeros = List.of(1,2,3,4);



for (int numeroPar : numeros){
if (numeroPar % 2 ==0){
    System.out.println(numeroPar+" é par");
}
        }
    }
}
