package Dia10;
import java.util.Scanner;

public class Exercicio09 {
    static double calcularSalarioLiquido (double salarioBruto,double porcentagemDesconto){
        return (salarioBruto) - (salarioBruto * porcentagemDesconto / (100));
    }
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite seu salário bruto");
        double bruto = Double.parseDouble(scanner.nextLine());

        System.out.println("digite a porcentagem descontada");
        double desconto = Double.parseDouble(scanner.nextLine());

        double descontoAplicado = calcularSalarioLiquido(bruto, desconto);

        System.out.println("===RESUMO SALÁRIO===");
        System.out.println("Salário bruto : R$"+bruto);
        System.out.println("Porcentagem Descontada : "+desconto+"%");
        System.out.printf("Salário Liquído : R$%.2f%n",+descontoAplicado);

        scanner.close();

    }

}
