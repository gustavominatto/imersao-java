package ExerciciosFixacao.POO.Data;

public class DataTeste {

    public static void main(String[]args){



        Data d1 = new Data();
        d1.dia = 1;
        d1.mes = 1;
        d1.ano = 1970;

        Data d2 = new Data(15,10);

        Data d3 = new Data(19,4, 2000);

       System.out.println(d1.obterData());
       System.out.println(d2.obterData());
       System.out.println(d3.obterData());
    }
}
