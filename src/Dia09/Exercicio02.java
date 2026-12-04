package Dia09;
import java.util.Scanner;

public class Exercicio02 {
    public  static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número do mês desejado: ");
        System.out.println("1 - Janeiro");
        System.out.println("2 - Fevereiro");
        System.out.println("3 - Março");
        System.out.println("4 - Abril");
        System.out.println("5 - Maio");
        System.out.println("6 - Junho");
        System.out.println("7 - Julho");
        System.out.println("8 - Agosto");
        System.out.println("9 - Setembro");
        System.out.println("10 - Outubro");
        System.out.println("11 - Novembro");
        System.out.println("12 - Dezembro");
        int mes = Integer.parseInt(scanner.nextLine() .strip() . toUpperCase());


        switch (mes){
            case 1,3,5,7,8,10,12 -> System.out.println(" tem 31 dias");
            case 4,6,9,11 -> System.out.println(" tem 30 dias");
            case 2 -> System.out.println(" tem 28 0u 29 dias");
            default -> System.out.println("Mês inválido, digite um mês válido");
        }
        scanner.close();
    }
}
