package Extrass;

import java.util.Scanner;

public class sistemaFuncionalFuncionarios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha a opção desejada:");
        System.out.println("1 - Cadastrar produtos");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Gerenciar estoque");
        System.out.println("4 - Registrar pedidos");
        System.out.println("5 - Consultar pedidos");
        System.out.println("6 - Atualizar status");
        System.out.println("7 - Relatório financeiro");
        System.out.println("8 - Gerenciar funcionários");
        System.out.println("0 - encerrar programa");
        int numeroSelecionado = Integer.parseInt(scanner.nextLine());

        //declarando todas as variaveis antes de switch para puxar de um case para outro
        //case 1
        String nomeProdutoCadastrado = "";
        double pesoProdutoCadastrado = 0.0, precoProdutoCadastrado = 0.0;
        int quantidadeProdutoCadastrado;

        //case 2

        while (numeroSelecionado != 0) {

            switch (numeroSelecionado) {
                case 1 -> {
                    System.out.println("Cadastre seu produto");

                    System.out.println("Nome do produto:");
                    nomeProdutoCadastrado = scanner.nextLine();

                    System.out.println("Peso do produto:");
                    pesoProdutoCadastrado = Double.parseDouble(scanner.nextLine());

                    System.out.println("Preço do produto:R$");
                    precoProdutoCadastrado = Double.parseDouble(scanner.nextLine());

                    System.out.println("Quantidade do produto:");
                    quantidadeProdutoCadastrado = Integer.parseInt(scanner.nextLine());

                    System.out.println("Deseja cadastrar outro produto ? (S/N)");
                    String novoCadastro = scanner.nextLine();
                    if (novoCadastro.equalsIgnoreCase("Nao")){
                        scanner.close();
                        break;
                    }if (novoCadastro.equalsIgnoreCase("Sim")) {
                        System.out.println("Novo cadastro de produto");
                    }else System.out.println("não indentificado");
                    //usar while quando aprender aqui, para decidir se cadastrar outro produto
                    break;

                }
                case 2 -> {
                    System.out.println("Produtos listados");
                    System.out.println("o produto listado foi " + nomeProdutoCadastrado);
                    System.out.println("Peso de :" + pesoProdutoCadastrado + " Kg");
                    System.out.println("Preço de R$" + precoProdutoCadastrado);
                }

                case 3 -> {
                    System.out.println("Gerenciamento do estoque");
                    System.out.println("no estoque consta");
                }

                case 4 -> System.out.println("Registro de pedidos ");
                case 5 -> System.out.println("Consultas de pedidos");
                case 6 -> System.out.println("Atualização de status");
                case 7 -> System.out.println("Relatório financeiro");
                case 8 -> System.out.println("Gerenciamento de funcionários");
            }

            if (numeroSelecionado == 0) {
                scanner.close();
                System.out.println("Programa encerrado");

            }
        }
    }
}
