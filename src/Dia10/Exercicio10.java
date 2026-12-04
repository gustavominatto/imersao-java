package Dia10;
public class Exercicio10 {
    static int menorDeTres (int a, int b, int c) {
        int menor = a;

        if (b < menor)
        {
            menor = b;
        }
        if (c < menor)
        {
            menor = c;
        }
        return menor;
    }
    public static void main (String[] args){
        System.out.println(menorDeTres(5,15,10));
    }
}
