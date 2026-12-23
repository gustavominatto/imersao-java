package ExerciciosFixacao.POO.Fixacao;

public class Conversao {

    public static final double IOF = 0.06;

    public static double dolarConvertido(double cotacaoDolar, double valorConverte){
        double calculoIof = cotacaoDolar*valorConverte *IOF;
        return cotacaoDolar*valorConverte + (calculoIof);
    }

}
