package ExerciciosFixacao.POO.Fixacao;

public class Retangulo {

    double l;
    double a;

    public double area(){
        return l*a;
    }
    public double perimetro(){
        return 2*(l+a);
    }
    public double diagonal(){
        return Math.sqrt(l* l + a* a);
    }
}
