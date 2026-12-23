package ExerciciosFixacao.POO.ProdutoDesconto;

public class ProdutoDesconto {

    double valorProduto;
    static double desconto = 0.25;

    ProdutoDesconto(double valorProdutoInicial){
        valorProduto = valorProdutoInicial;
    }

    double DescontoProduto(){
        return valorProduto - (valorProduto*desconto);

     }
    }


