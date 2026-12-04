package Dia12;

import java.util.ArrayList;
import java.util.List;
import  java.util.Collections;
public class Exercicio08 {
    public static void main (String[] args){

        List<String> ordem = new ArrayList<>(List.of("Alberto", "Carlos", "Ana", "Beto"));
        Collections.sort(ordem);
        System.out.println(ordem);
    }

}
