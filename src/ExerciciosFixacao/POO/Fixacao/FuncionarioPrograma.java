package ExerciciosFixacao.POO.Fixacao;

import java.util.Scanner;

public class FuncionarioPrograma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Funcionario func = new Funcionario();

        System.out.println("Nome: ");
        func.nome = scanner.nextLine();

        System.out.println("Salário: ");
        func.salarioBruto = Double.parseDouble(scanner.nextLine());

        System.out.println("Taxa: ");
        func.taxa = Double.parseDouble(scanner.nextLine());

        System.out.println("Funcionario :" +func.nome+",  $"+ func.SalarioLiquido());

        System.out.println("Qual a porcentagem de aumento salarial ? : ");
        func.porcentagem = Double.parseDouble(scanner.nextLine());

        System.out.printf("Funcionario Atualizado : %s , $ %.2f", func.nome , func.aumentoSalarial());

    }
}
