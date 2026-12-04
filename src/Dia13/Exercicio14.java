package Dia13;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int contador = 1;
        int aleatorio = (int) (Math.random()*100)+1;
        boolean menu = true;
        int numero;


        while (menu) {
            {
                System.out.println("acerte o numero aleatorio entre 0 e 100 :");
                numero = Integer.parseInt(scanner.nextLine());

            }if (numero == aleatorio) {
                System.out.println("parabéns você acertou! em " + contador + ", tentativas");
                System.out.println("o numero era " + aleatorio);
                menu = false;
            } else if (numero > aleatorio) {
                System.out.println("numero menor, tente novamente");
                contador++;
            }else if (numero < aleatorio) {
                System.out.println("numero maior, tente novamente");
                contador++;
            }
        }
scanner.close();
    }
}
