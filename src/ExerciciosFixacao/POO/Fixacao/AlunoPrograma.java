package ExerciciosFixacao.POO.Fixacao;

import java.util.Scanner;

public class AlunoPrograma {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Aluno a = new Aluno();
        System.out.println("Digite seu nome: ");
        a.nome = scanner.nextLine();

        System.out.println("Digite as 3 notas :");
        a.nota1 =Double.parseDouble(scanner.nextLine());
        a.nota2 =Double.parseDouble(scanner.nextLine());
        a.nota3 =Double.parseDouble(scanner.nextLine());

        System.out.println("Soma final "+ a.soma()+" Pontos");

        if (a.soma() >=0 && a.soma() <60.0){
            System.out.println("Reprovado");
            System.out.printf("Faltam: %.2f Pontos para atingir a média 60.0" , (60 - a.soma()));
        }
        else if (a.soma()>=60.0 && a.soma()<=100.0){
            System.out.println("Aprovado");
        }else System.out.println("Pontuação menor que 0 ou passa de 100 pontos, digite novamente");

        scanner.close();
    }
}
