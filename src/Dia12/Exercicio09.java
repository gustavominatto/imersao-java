package Dia12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Exercicio09 {
    public static void main (String[] args){

        List<String> ordem = new ArrayList<>(List.of("Gustavo", "Ana", "Beto", "Osvaldo"));
        Collections.sort(ordem);
        Collections.reverse(ordem);
        System.out.println(ordem);
    }
}
