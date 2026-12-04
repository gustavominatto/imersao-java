package Dia15;

import java.util.Scanner;

public class ViewClientes{

    private final ControllerClientes controller;
    private final Scanner scanner;

    public ViewClientes(ControllerClientes controller, Scanner scanner){
        this.controller = controller;
        this.scanner = scanner;
    }
    public void iniciar(){
        int opcao;

        do{
            apresentarMenu();
            opcao = lerOpcao();

            switch (opcao){
                case 1-> cadastrar();
               case 2-> System.out.println(controller.listar());
               case 3 -> buscarPorNome();
               case 4-> atualizar();
               case 5-> remover();
               case 6-> nomeOrdem();
               case 7-> quantidadeClientes();
               case 8-> buscarPorEmail();
               case 0-> System.out.println("Encerrando o sistema, até logo!");
                default -> System.out.println("Opção inválida, tente novamente. ");
            }
            System.out.println();
        }while(opcao !=0);
    }
    private void apresentarMenu(){
        System.out.println("""
                ============================
                    CADASTRO DE CLIENTES
                ============================

                1-Cadastrar cliente
                2-Listar clientes
                3-Buscar por nome
                4-Atualizar cliente
                5-Remover cliente
                6-Ordenar por nome
                7-Total clientes
                8-Busca por email
                0-Sair
                """);
        System.out.println("Escolha uma opção: ");
    }
 private int lerOpcao(){
        String entrada = scanner.nextLine().strip();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e){
            return -1;
        }
 }
 private void cadastrar(){
     System.out.println("Nome: ");
     String nome = scanner.nextLine();

     System.out.println("E-mail: ");
     String email =scanner.nextLine();

     System.out.println("Telefone: ");
     String telefone = scanner.nextLine();

     System.out.println("Cidade: ");
     String cidade = scanner.nextLine();

     System.out.println(controller.cadastrar (nome, email, telefone, cidade));
 }
 private void buscarPorNome(){
     System.out.println("Digite parte do nome: ");
     String trecho = scanner.nextLine();
     System.out.println(controller.buscaPorNome(trecho));
 }
 private void atualizar(){
     System.out.println(controller.listar());
     System.out.println("Id do Cliente que deseja atualizar: ");
     int id = lerOpcao();

     Cliente cliente = controller.buscarPorId(id);
     if (cliente == null){
         System.out.println("Erro: não existe cliente com o id "+id+".");
         return;
     }
     System.out.println("Novo nome (" +cliente.getNome()+"):");
     String nome = scanner.nextLine();
     if (nome.isEmpty()) {
         nome = cliente.getNome();
     }

     System.out.println("Novo e-mail (" + cliente.getEmail()+"): " );
     String email = scanner.nextLine();
     if (email.isEmpty()) {
         email = cliente.getEmail();
     }

     System.out.println("Novo Telefone ("+ cliente.getTelefone()+"): ");
     String telefone = scanner.nextLine();
     if (telefone.isEmpty()) {
         telefone = cliente.getTelefone();
     }

     System.out.println("Nova Cidade ("+ cliente.getCidade()+"): ");
     String cidade = scanner.nextLine();
     if (cidade.isEmpty()) {
         cidade = cliente.getCidade();
     }
     System.out.println(controller.atualizar(id,nome,email,telefone,cidade));
 }
 private void remover (){
     System.out.println(controller.listar());
     System.out.println("Id do cliente que deseja remover: ");
     int id = lerOpcao();
     System.out.println("Tem certeza que quer remover o id:"+id+" S/N");
     String opcaoSelecionada = scanner.nextLine();

     switch (opcaoSelecionada){
        case "S","s"-> System.out.println(controller.remover(id));
        case "N","n" -> { return;
        }
         default -> System.out.println("opção inválida");
    }
}
    private void nomeOrdem(){
        System.out.println(controller.ordenarNome());
    }
    private void quantidadeClientes(){
        System.out.println("total de clientes cadastrados :"+controller.totalClientes()+" Clientes");
    }
    private void buscarPorEmail(){
        System.out.println("Digite parte do e-mail :");
        String trechoEmail = scanner.nextLine();
        System.out.println(controller.buscaPorEmail(trechoEmail));
    }
}
