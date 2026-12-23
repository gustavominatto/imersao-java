package ExerciciosFixacao.POO.ExComOO;

import ExerciciosFixacao.POO.Triangulo.Triangulo;

import java.util.Scanner;
//medidas do triângulo Usand Orientação objetos, Problema igual o do ProblemaSemOO

public class ProblemaComOO {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //instanciei a classe Triangulo aqui
Triangulo x,y;
x = new Triangulo();
y = new Triangulo();

        System.out.println("Digite as medidas do triângulo X");
        x.a = Double.parseDouble(scanner.nextLine());
        x.b = Double.parseDouble(scanner.nextLine());
        x.c = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite as medidas do triângulo Y");
        y.a = Double.parseDouble(scanner.nextLine());
        y.b = Double.parseDouble(scanner.nextLine());
        y.c = Double.parseDouble(scanner.nextLine());

        double areaX = x.area();

        double areaY = y.area();

        System.out.printf("Area X :%.4f%n", +areaX );
        System.out.printf("Area Y :%.4f%n", +areaY);

        if (areaX > areaY){
            System.out.println("Area de X é maior");
        } else System.out.println("Area de Y é maior");

        scanner.close();
    }

}
