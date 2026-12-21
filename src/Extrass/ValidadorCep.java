package Extrass;

import java.util.Scanner;

public class ValidadorCep {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Digite seu cep");
            String lerCep = scanner.nextLine();

            String cep = lerCep.replace("-", "");

            System.out.println(cep);
            if (cep.length () == 8){
                System.out.println("aprovado");
            }else System.out.println("Reprovado");

            scanner.close();
        }
    }
//projeto pausado até finalizar for e while, para verificação de numeros etc...
