/*package Extras.POO;

import java.util.Scanner;
//medidas do triângulo sem usar Orientação objetos, proximo exercicio já usaremos OO, no EX ProblemaComOO

public class ProblemaSemOO {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double xA,xB,xC, yA,yB,yC ;

        System.out.println("Digite as medidas do triângulo X");
        xA = Double.parseDouble(scanner.nextLine());
        xB = Double.parseDouble(scanner.nextLine());
        xC = Double.parseDouble(scanner.nextLine());

        System.out.println("Digite as medidas do triângulo Y");
        yA = Double.parseDouble(scanner.nextLine());
        yB = Double.parseDouble(scanner.nextLine());
        yC = Double.parseDouble(scanner.nextLine());

        double p = (xA+xB+xC)/2.0;
        double areaX = Math.sqrt(p * (p - xA) * (p -xB) * (p - xC));

        p = (yA+yB+yC)/2.0;
        double areaY = Math.sqrt(p * (p - yA) * (p - yB) * (p - yC));

        System.out.printf("Area X :%.4f%n", +areaX );
        System.out.printf("Area Y :%.4f%n", +areaY);

        if (areaX > areaY){
            System.out.println("Area de X é maior");
        } else System.out.println("Area de Y é maior");

    scanner.close();
    }

}
*/