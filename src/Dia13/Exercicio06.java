package Dia13;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean sistema = true;
int idade =0;
        while (sistema) {

            {
                System.out.println("Digite idade");
                idade = Integer.parseInt(scanner.nextLine());
            }
            if (idade < 0) {
                System.out.println("inválido");
            } else sistema =false;
        }
        System.out.println("idade digitada é "+idade);
   scanner.close();
    }

}



