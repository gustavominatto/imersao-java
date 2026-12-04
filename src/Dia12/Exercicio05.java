package Dia12;

import java.util.List;
import java.util.ArrayList;
public class Exercicio05 {
    public static void main (String[] args){

        List <String> nomes = new ArrayList<>(List.of("teste", "não", "Funciona"));
            nomes.remove(1);
            System.out.println((nomes));
    }
}
