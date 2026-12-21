package ExerciciosFixacao.POO;

import ExerciciosFixacao.POO.Data.Data;

public class ValorVsReferencia {
    public static void main(String[] args) {

        double a = 2;
        double b = a;//Atribuição por valor(tipo primitivo)

        a++;
        b--;

        System.out.println(a+" "+b);

        Data d1 = new Data(1,6 ,2022);
                Data d2 = d1;//Atribuição por referência(objeto)

        d1.dia = 31;
        d2.mes = 12;

        d1.ano = 2024;

        System.out.println(d1.obterData());
        System.out.println(d2.obterData());

voltarDataParaValorPadrao(d1);

        System.out.println(d1.obterData());
        System.out.println(d2.obterData());

        int c =5;
        alterarPrimitivo(c);
        System.out.println(c);
    }
    static void voltarDataParaValorPadrao (Data d){
        d.dia=1;
        d.mes=1;
        d.ano=1970;
    }
    static void alterarPrimitivo(int a){
        a++;
    }
}
