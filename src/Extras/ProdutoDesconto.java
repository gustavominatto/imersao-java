package Extras;

public class AreaCirc {

    String nomeProduto;
    double valorProduto;
    static double desconto = 0.25;

    AreaCirc(double valorProdutoInicial){
        valorProduto = valorProdutoInicial;
    }

    double area(){
        return desconto*valorProduto -(valorProduto)  ;
    }

}
