package Dia06;
import java.util.Scanner;

public class Exercicio07 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        int x = 5;

        System.out.println(x);
        //imprime o numero de 5, que foi colocado acima

        System.out.println(x++);
        System.out.println(x);
//aparece primeiro o 5 novamente e depos 6, sendo adicionado 1 com "x"


        scanner.close();

    }
}
