package Dia15;

import java.util.ArrayList;
import java.util.List;

public class ServiceProduto {
    private final List<Produto> produtos = new ArrayList<>();
    private int proximoId = 1;

    private int indiceDe(int id) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public Produto cadastrar(String nome, String tipo, double preco, double peso, int quantidade) {
        Produto produto = new Produto(proximoId, nome, tipo, preco, peso, quantidade);
        produtos.add(produto);
        proximoId++;
        return produto;
    }

    public List<Produto> todosProdutos() {
        List<Produto> ativos = new ArrayList<>();
        for (Produto produto : produtos) {
            if (produto.isAtivo()) {
                ativos.add(produto);
            }
        }
        return ativos;
    }

    public Produto buscaPorId(int id) {
        int indice = indiceDe(id);
        if (indice == -1) {
            return null;
        }
        return produtos.get(indice);
    }

    public boolean atualizados(int id, String nome, String tipo, double preco, double peso, int quantidade) {
        Produto produto = buscaPorId(id);
        if (produto == null) {
            return false;
        }
        produto.setNome(nome);
        produto.setTipo(tipo);
        produto.setPreco(preco);
        produto.setPeso(peso);
        produto.setQuantidade(quantidade);
        return true;
    }

    public boolean remover (int id){
        int indice = indiceDe(id);
        if (indice == -1){
            return false;
        }
        produtos.get(indice).setAtivo(false);
        return true;
    }
}
