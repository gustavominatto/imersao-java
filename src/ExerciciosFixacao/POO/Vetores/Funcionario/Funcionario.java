package ExerciciosFixacao.POO.Vetores.Funcionario;

import ExerciciosFixacao.POO.Vetores.Pensionato.PensionatoEntidades;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Funcionario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<FuncionarioEntidades> trabalho = new ArrayList<>();

        System.out.println("Quantas pessoas vão trabalhar ? ");
        int qtd = scanner.nextInt();

        for (int i = 1; i <= qtd; i++) {
            scanner.nextLine();
            System.out.println("Funcionario: #" + i + ":");
            System.out.println("Id :");
            Integer id = scanner.nextInt();
            System.out.println("Nome :");
            String nome = scanner.next();
            System.out.println("Salário :$");
            Double salario = scanner.nextDouble();
            trabalho.add(new FuncionarioEntidades(id, nome, salario));
        }
        System.out.println("Qual usuario deseja alterar ? digite o id: ");
        int idAlterar = scanner.nextInt();

        boolean encontrado =false;

        for (FuncionarioEntidades f : trabalho) {
            if (f.getId() == idAlterar) {
                encontrado = true;
                System.out.println("porcetagem de aumento do salario: ");
                double porcentagem = scanner.nextDouble();
                f.alterarSalario(porcentagem);
            }
        }
        if (encontrado == false) {
            System.out.println("Não existe esse id:");
        }

        for (FuncionarioEntidades f : trabalho){
            System.out.println("Lista Funcionarios " + f);

        }

    }
}
