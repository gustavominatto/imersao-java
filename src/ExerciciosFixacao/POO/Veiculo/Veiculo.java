package ExerciciosFixacao.POO.Veiculo;

public class Veiculo {
    String marca;
    String modelo;
    int ano;
    double valor;

    Veiculo (String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
    Veiculo(String marca, String modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }
    Veiculo (String marca, String modelo, int ano, double valor){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
    }

    String exibirInformacoes(){
        return "Marca:"+marca+" \nModelo:"+modelo+"\nAno:"+ano+"\nValor:R$"+valor +"\n";
    }

    double calcularDesconto(){
        return valor - ( valor * 0.10);
    }
}
