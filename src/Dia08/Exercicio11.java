package Dia08;
import java.util.Scanner;

public class Exercicio11 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o horário desejado entre 00h e 23h: ");
        int hora = Integer.parseInt(scanner.nextLine());

        if (hora >=19 && hora <=23 ) {
            System.out.println("Boa noite");
        } else if (hora >=12 && hora <=18) {
            System.out.println("Boa tarde");
        } else if (hora >=06 && hora <=11){
            System.out.println("Bom dia");
        } else if (hora >=0 && hora <=5) {
            System.out.println("Boa noite");
        }else {
            System.out.println("horário invalido");
        }

        scanner.close();
    }
}
