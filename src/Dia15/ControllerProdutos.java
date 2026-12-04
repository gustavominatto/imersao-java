package Dia15;

import java.util.List;

public class ControllerProdutos {
    private final ServiceProduto service;

    public ControllerProdutos(ServiceProduto service) {
        this.service = service;
    }

    public String cadastrar(String nome, String tipo, double preco, double peso, int quantidade) {
        if (nome == null || nome.isBlank()) {
            return "Erro: o nome é obrigatório";
        }
        Produto produto = service.cadastrar(nome.strip(), tipo.strip(), preco, peso, quantidade);
            return "Produto cadastrado com sucesso, seu id é: "+produto.getId();
    }

    public String listar() {
        List<Produto> produtos = service.todosProdutos();

        if (produtos.isEmpty()) {
            return "Nenhum Produto cadastrado";
        }
        StringBuilder saida = new StringBuilder();
        System.out.printf("--- PRODUTOS CADASTRADOS ---\n");
        System.out.printf("[%s] %15s %15s %15s %15s %15s", "ID", "NOME", "TIPO", "PREÇO", "PESO", "QUANTIDADE\n");
        for (Produto produto : produtos) {
            saida.append(produto).append("\n");
        }
        return saida.toString().strip();
    }

    public String atualizar(int id, String nome, String tipo, double preco, double peso, int quantidade) {
        if (service.buscaPorId(id) == null) {
return "Erro, não existe Produto com o id "+id +".";
        }
        if (nome.isBlank()){
            return "Erro: o nome é obrigatório";
        }
        service.atualizados(id, nome.strip(), tipo.strip(), preco, peso, quantidade);
        return "Produto atualizado com sucesso";
    }

    public String remover(int id){
        boolean removido =  service.remover(id);
        if (!removido) {
            return "Erro: Produto com id " + id + " não existe.";
        }
                return "Produto removido com sucesso";
            }

            public Produto buscarPorId(int id){
        return service.buscaPorId( id);
            }
        }