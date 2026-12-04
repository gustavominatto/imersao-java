package Dia10;
import java.util.Scanner;

public class Exemplos {
    //metodos

    //saudação para a pessoa que inicia o programa no terminal
    static void boasVindas() {
        System.out.println("olá,seja bem vindo ao nosso programa");
    }
//verifica a quantidade no estoque, se tem cliente consegue comprar, se não aparece mensagem recusando
    static boolean verificarEstoque(int estoque, int quantidade) {
        if (quantidade <= 0 || estoque < quantidade) {
            System.out.println("Não é possivel realizar a comprar");
        } else if (estoque >= quantidade) {
            return true;
        }
        return false;
    }
//faz o calculo do subtotal, preco da unidade*quantidade de produtos
    static double calcularSubtotal(double precoUn, int quantidade) {
        return quantidade * precoUn;
    }
    //faz o calculo do desconto, produto*0,05 ou 0,10 dependendo do valor
    static double calcularDesconto(double subtotal) {
        if (subtotal < 100) {
            System.out.println("sem desconto");
        } else if (subtotal >=100 && subtotal <= 300) {
            return subtotal * 0.05 ;
        } else {
            return subtotal * 0.10;
        }
        return 0;
    }
    //faz o calculo do valor final do produto, produto - desconto = produto final
    static double valorFinal(double subtotal, double desconto){
        return subtotal-desconto;
    }
    //faz o calculo de o que resta no estoque, quantidade em estoque - quantidade que cliente deseja comprar
    static int calcularEstoqueRestante (int quantidadeEstoque, int quantidadeDesejada){
        return quantidadeEstoque-quantidadeDesejada;
    }
    //mostra o resumo completo, nome que cliente colocou no produto, valores, estoque, etc...
    static void mostrarResumo (String nomeProduto, double subtotal, double desconto, double valorComDesconto,int estoqueRestante){
        System.out.println("nome do produto :"+nomeProduto);
        System.out.printf("Subtotal é R$%.2f%n",+subtotal);
        System.out.printf("Desconto R$%.2f%n",+desconto);
        System.out.printf("Valor Final R$%.2f%n",+valorComDesconto);
        System.out.println("Estoque restante :"+estoqueRestante);
    }

    //Principal, vai executar o programa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //saudação descrita no metodo
        boasVindas();
        //pede ao cliente o nome, e com scanner, salva na variavel nomeProduto, o que cliente digitou
        System.out.println("nome do produto: ");
        String nomeProduto = scanner.nextLine();
//pede ao cliente informação e salva na variavel desejada
        System.out.println("Preço unitário: ");
        double precoUnidade = Double.parseDouble(scanner.nextLine());
//pede ao cliente informação e salva na variavel desejada
        System.out.println("Quantidade em estoque: ");
        int quantidadeEstoque = Integer.parseInt(scanner.nextLine());
//pede ao cliente informação e salva na variavel desejada
        System.out.println("Quantas unidades você deseja comprar : ");
        int quantidadeDesejada = Integer.parseInt(scanner.nextLine());

//verifica o estoque com boolean, usando o metodo la de cima, verificarEstoque
        boolean estoque = verificarEstoque(quantidadeEstoque, quantidadeDesejada);
//usa o if para verificar o estoque, que "se" estoque é verdadeiro, no caso tem, ele autoriza a compra, usando o boolean acima
        if (estoque) {
            System.out.println("Compra autorizada!");
//verifica o subtotal, usando o metodo la de cima, calcularSubtotal
            double subtotal = calcularSubtotal(precoUnidade, quantidadeDesejada);

//verifica o desconto, usando o metodo la de cima, calcularDesconto
            double desconto =calcularDesconto(subtotal);

//verifica o desconto, usando o metodo la de cima, ValorComDesconto
            double valorComDesconto = valorFinal(subtotal, desconto );

//verifica o estoque restante, usando o metodo la de cima, calcularEstoqueRestante
            int estoqueRestante = calcularEstoqueRestante(quantidadeEstoque, quantidadeDesejada);

//Mostra o resumo, usando o resumo lá de cima mostrarResumo, usado com void, somente para imprimir, não devolvendo nenhum valor
            mostrarResumo(nomeProduto,subtotal,desconto,valorComDesconto,estoqueRestante);
        }
        //finaliza
        scanner.close();
    }
}
