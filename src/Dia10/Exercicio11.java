package Dia10;
import java.util.Scanner;

public class Exercicio11 {

    static double calcularImposto (double salario) {

        double imposto = 0;

        if (salario <=2000){
            imposto = 0;
        } else if (salario <=5000) {
            imposto = salario*0.10;
        } else imposto = salario*0.20;
        return imposto;
    }
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o salário R$");
        double salario1 = Double.parseDouble(scanner.nextLine());

        double calculoSalario = calcularImposto(salario1);
        System.out.printf("Valor do imposto é de R$%.2f%n",+calculoSalario );
        System.out.printf("Salário liquido ficou R$%.2f%n",+ (salario1 - calculoSalario));
        scanner.close();
        }
    }
