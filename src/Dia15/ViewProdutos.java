package Dia15;

import java.util.Scanner;

public class ViewProdutos {

    private final ControllerProdutos controller;
    private final Scanner scanner;

    public ViewProdutos(ControllerProdutos controller, Scanner scanner){
        this.controller = controller;
        this.scanner = scanner;
    }
    public void iniciarP(){
        int opcao;

        do {
            apresentarMenu();
            opcao = lerOpcao();
            switch (opcao){
                case 0 -> scanner.close();
                case 1-> cadastrar();
                case 2 -> System.out.println(controller.listar());
                case 3 -> atualizar();
                case 4 -> remover();
                default -> System.out.println("opção inválida, tente novamente.");
            }
            System.out.println();
        }while (opcao !=0);
    }
private void apresentarMenu(){
    System.out.println("""
            ============================
                CADASTRO DE PRODUTOS
            ============================

            1-Cadastrar produto
            2-Listar produtos
            3-Atualizar produtos
            4-Remover produto
            0-Sair
            """);
    System.out.println("Escolha uma opção: ");
}
private int lerOpcao(){
        String entrada = scanner.nextLine().strip();
    try {
        return Integer.parseInt(entrada);
    }catch (NumberFormatException e){
        return -1;
        }
    }
    private void cadastrar(){
        System.out.println("Nome do produto ");
        String nome = scanner.nextLine();

        System.out.println("Tipo produto ");
        String tipo = scanner.nextLine();

        System.out.println("Preco produto ");
        double preco = Double.parseDouble(scanner.nextLine());

        System.out.println("Peso produto ");
        double peso = Double.parseDouble(scanner.nextLine());

        System.out.println("Quantidade produto ");
        int quantidade = Integer.parseInt(scanner.nextLine());

        System.out.println(controller.cadastrar(nome, tipo, preco, peso,quantidade));
    }

    private void atualizar() {
        System.out.println(controller.listar());
        System.out.println("Id produto que deseja atualizar, ");
        int id = lerOpcao();

        Produto produto = controller.buscarPorId(id);
        if (produto == null) {
            System.out.println("Erro: não existe produto com id " + id + ".");
            return;
        }
        System.out.println("Novo nome (" + produto.getNome() + "):");
        String nome = scanner.nextLine();
        if (nome.isEmpty()) {
            nome = produto.getNome();
        }
        System.out.println("Novo tipo (" + produto.getTipo() + ")");
        String tipo = scanner.nextLine();
        if (tipo.isEmpty()) {
            tipo = produto.getTipo();
        }

        System.out.println("Novo preço (" + produto.getPreco() + ")");
        String precoNovo = scanner.nextLine();
        double preco ;
        if (precoNovo.isEmpty()) {
            preco = produto.getPreco();
        } else  {
             preco = Double.parseDouble(precoNovo);
        }

        System.out.println("Novo Peso (" + produto.getPeso() + ")");
        String pesoNovo = scanner.nextLine();
        double peso;
    if (pesoNovo.isEmpty()){
        peso = produto.getPeso();
        } else {
        peso = Double.parseDouble(pesoNovo);
    }

        System.out.println("Nova Quantidade ("+produto.getQuantidade());
        String quantidadeNovo = scanner.nextLine();
        int quantidade;
        if (quantidadeNovo.isEmpty()){
            quantidade = produto.getQuantidade();
        } else {
            quantidade = Integer.parseInt(quantidadeNovo);
        }
        System.out.println(controller.atualizar(produto.getId(), nome,tipo,preco,peso,quantidade));
    }
    private void remover(){
        System.out.println(controller.listar());
        System.out.println("qual id do produto deseja remover ?");
        int id =lerOpcao();
        System.out.println("tem certeza que deseja remover o id "+id+" ? (S/N)");
        String opcaoSelecionada = scanner.nextLine();

        switch (opcaoSelecionada){
            case "S", "s" -> System.out.println(controller.remover((id)));
            case "N", "n" -> System.out.println("Seu produto não foi removido");
            default -> System.out.println("opção inválida");
        }
    }
}
