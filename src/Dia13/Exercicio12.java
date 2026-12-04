package Dia13;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int numeroAnterior = 0;
        int numeroAtual=1;
        int proximo = 0;
        int limite;


        System.out.println("digite o limite");
        limite =Integer.parseInt(scanner.nextLine());

        while (numeroAnterior <=limite){
            {
                System.out.println(numeroAnterior);
                proximo =numeroAnterior + numeroAtual;
                numeroAnterior =numeroAtual;
                numeroAtual = proximo;
            }
         }
        scanner.close();
    }
}