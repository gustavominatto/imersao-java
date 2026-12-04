package Dia13;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args){
Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero para fazer contagem regressiva");
        int contador = Integer.parseInt(scanner.nextLine());

        while (contador >=1){
            System.out.println(contador);
            contador--;
        }
        scanner.close();
    }
}
//apliquei para que a pessoa digite o numero desejado, e ele faz a contagem regressiva