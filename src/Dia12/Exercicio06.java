package Dia12;


import java.util.ArrayList;
import java.util.List;

public class Exercicio06 {
    public static void main (String[] args){

        List <String> lista01 = new ArrayList<>( List.of("teste1", "teste2"));
        List <String> lista02 = new ArrayList<>(List.of("teste3", "teste4"));
        List <String> lista03 = new ArrayList<>();
        lista03.addAll(lista01);
        lista03.addAll(lista02);

        System.out.println(lista03);

    }
}
