package Dia08;
import java.util.Scanner;

public class Exercicio14 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite idade pessoa 1 ");
        int idade1 = Integer.parseInt(scanner.nextLine());
        System.out.println("digite idade pessoa 2 ");
        int idade2 = Integer.parseInt(scanner.nextLine());

        if (idade1 < idade2 ){
            System.out.println("a pessoa 2 é mais velha, tendo "+idade2+" anos");
        } else if (idade1 == idade2) {
            System.out.println("eles tem a mesma idade "+ idade1 +" anos, pessoa 1, e "+idade2 +" anos pessoa 2");
        }else {
            System.out.println("a pessoa 1 é mais velha, tendo "+idade1 +" anos");
        }
scanner.close();
    }
}
