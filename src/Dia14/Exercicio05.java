package Dia14;

import java.util.List;

public class Exercicio05 {
    public static void main(String[] args){

        List<String>nomes = List.of("Ana","Joao","Bruno");

        for (int i = 0; i <nomes.size(); i++) {
            System.out.println((i+1)+"- " +nomes.get(i));
        }
    }
}
