package Dia10;
import java.util.Scanner;

public class Exercicio13 {

    static double leDados (){
       Scanner scanner = new Scanner(System.in);
        double numero = Double.parseDouble(scanner.nextLine());
        return numero;

    } static double processaNum (double numero){
        return numero * 2;

    } static void apresentaD(double resultado){
        System.out.println("numero apresentado é "+resultado);
    }

    public static void main (String[] args){

        System.out.println("digite um numero");
       double numeroDigitado = leDados();
       double numeroProcessado = processaNum(numeroDigitado);
       apresentaD(numeroProcessado);

    }
}