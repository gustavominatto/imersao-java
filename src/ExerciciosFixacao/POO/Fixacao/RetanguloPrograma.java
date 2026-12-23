package ExerciciosFixacao.POO.Fixacao;

import java.util.Scanner;

public class RetanguloPrograma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Retangulo Ret = new Retangulo();

        System.out.println("Largura e Altura do retângulo: ");
        Ret.l = Double.parseDouble(scanner.nextLine());
        Ret.a = Double.parseDouble(scanner.nextLine());

        System.out.println();

        System.out.printf("Area %.2f%n ", Ret.area());
        System.out.printf("Perimetro %.2f%n ", Ret.perimetro());
        System.out.printf("Diagonal %.2f%n ", Ret.diagonal());

scanner.close();
    }

}
