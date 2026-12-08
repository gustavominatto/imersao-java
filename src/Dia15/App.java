package Dia15;

import java.io.IOException;
import java.util.Scanner;

public class App {

    public static void main (String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);


        System.out.println("qual entidade deseja cadastrar ?");
        System.out.println("""
                1 - Cliente
                2 - Produto
                3 - Encerrar programa 
                """);
        System.out.println("Escolha uma opção: ");
        int opcaoEscolhida = Integer.parseInt(scanner.nextLine());

        ServiceClientes service = new ServiceClientes();
        ControllerClientes controller = new ControllerClientes(service);
        ViewClientes view = new ViewClientes(controller, scanner);
        service.carregarClientes();

        ServiceProduto serviceP = new ServiceProduto();
        ControllerProdutos controllerP = new ControllerProdutos(serviceP);
        ViewProdutos viewP = new ViewProdutos(controllerP, scanner);


        switch (opcaoEscolhida) {
            case 1 -> view.iniciar();
            case 2 -> viewP.iniciarP();
            case 3 -> System.out.println("Programa Finalizado");
            default -> System.out.println("Opção inválida, tente novamente");
        }
        service.salvarClientes();
        System.out.println("Salvamento executado!");

        scanner.close();
    }

}
