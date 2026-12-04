package Dia05;
import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("qual o raio do circulo");
        double raio = Double.parseDouble(scanner.nextLine());

        System.out.println("a area é :"+ (Math.PI * raio* raio));


        scanner.close();
    }
}
