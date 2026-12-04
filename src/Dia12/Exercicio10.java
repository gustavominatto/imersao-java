package Dia12;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Exercicio10 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        List <String> itemSelec = new ArrayList<>(List.of("1- Batata","2- Macarrão","3-Polenta"));

        System.out.println(itemSelec);
        System.out.println("digite o numero do item que deseja remover : ");
        int removeLista = Integer.parseInt(scanner.nextLine());

       itemSelec.remove(removeLista -1);
        System.out.println("lista atualizada"+itemSelec);

        scanner.close();
    }
}
