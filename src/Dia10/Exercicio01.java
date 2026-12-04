package Dia10;
import java.util.Scanner;

public class Exercicio01 {

    static double calcularArea(double base, double altura){

        return base * altura;
    }
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a base : ");
        double base = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite a altura");
        double altura =Double.parseDouble(scanner.nextLine());

        double area = calcularArea(base,altura);

        System.out.println("a area é de "+ area);

        scanner.close();
    }
}
