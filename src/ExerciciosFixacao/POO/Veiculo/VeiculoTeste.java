package ExerciciosFixacao.POO.Veiculo;

public class VeiculoTeste {
    public static void main(String[] args) {

        Veiculo v1 = new Veiculo("Volkswagen", "Polo");

        Veiculo v2 = new Veiculo("Honda", "Civic SI", 2008);

        Veiculo v3 = new Veiculo("BMW", "M3 Competition", 2018, 349410.00 );

        System.out.println(v1.exibirInformacoes()+"\n"+ v2.exibirInformacoes()+"\n"+v3.exibirInformacoes()+"Desconto: R$"+v3.calcularDesconto());
    }
}
