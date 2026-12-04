package Dia09;
import java.util.Scanner;

public class Exercicio07 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("qual seu sexo ? M ou F : ");
        String inicial = scanner.nextLine().strip().toUpperCase();

        switch (inicial){
            case "M" -> System.out.println("Masculino");
            case "F" -> System.out.println("Feminino");
            default -> System.out.println("nenhuma letra selecionada");
        }
scanner.close();
    }
}
