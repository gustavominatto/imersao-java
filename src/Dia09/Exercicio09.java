package Dia09;
import java.util.Scanner;

public class Exercicio09 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero : ");
        double numero1 = Double.parseDouble(scanner.nextLine().strip());

        System.out.println("Qual operação deseja usar ? +, -, * ou / : ");
        String operacao = scanner.nextLine();

        System.out.println("digite o outro numero : ");
        double numero2 = Double.parseDouble(scanner.nextLine());

        switch (operacao){
            case "+" -> System.out.println("Resultado: "+ (numero1 + numero2));
            case "-" -> System.out.println("Resultado: " + (numero1 - numero2));
            case "*" -> System.out.println("Resultado: "+ numero1 * numero2);
            case  "/" -> {
                if (numero2 == 0) {
                    System.out.println("Divisão por zero não é permitida");
                } else {
                    System.out.println("Resultado: "+ (numero1 / numero2));
                }
            }
            default -> System.out.println("operação inválida");
        }
        scanner.close();
    }
}

