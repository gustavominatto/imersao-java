package Dia12;

import java.util.ArrayList;
import java.util.List;


public class Exercicio12 {
    public static void main (String[] args){

        List <String> nomes = new ArrayList<>(List.of("Ana", "João", "Claudio", "Adam"));

        for (String nome :nomes ){
        if (nome.startsWith("A")){
            System.out.println(nome);
            }
        }
    }
}
