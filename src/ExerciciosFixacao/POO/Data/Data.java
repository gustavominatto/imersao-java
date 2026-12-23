package ExerciciosFixacao.POO.Data;

public class Data {

    int dia;
    int mes;
    int ano;

Data (){

}

    Data  (int diaInicial, int mesInicial) {
        dia = diaInicial;
        mes = mesInicial;

    }

    Data(int diaInicial, int mesInicial, int anoInicial) {
        dia = diaInicial;
        mes = mesInicial;
        ano = anoInicial;
    }

    String obterData() {
        return String.format("%d/%d/%d", dia, mes, ano);
    }
}
