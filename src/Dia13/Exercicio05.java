package Dia13;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args){
Scanner scanner = new Scanner(System.in);

        int soma = 0 ;
        boolean continuar = true;
        int maior= Integer.MIN_VALUE;

                while (continuar) {
                    System.out.println("Digite o numero (ou 'fim', para finalizar o programa");
                    String digitado = scanner.nextLine().strip();

                    if (digitado.equalsIgnoreCase("fim")){
                        continuar =false;
                    } else { int numero = Integer.parseInt(digitado);
                        if (numero > maior){
                            maior = numero;
                        }
                    }
        }
        System.out.println(maior);
    }
}
