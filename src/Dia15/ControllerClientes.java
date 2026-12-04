package Dia15;
import java.util.List;

public class ControllerClientes {

    private final ServiceClientes service;

    public ControllerClientes(ServiceClientes service) {
        this.service = service;
    }

    public String cadastrar(String nome, String email, String telefone, String cidade) {
        if (nome == null || nome.isBlank()) {
            return "Erro: o nome é obrigatório.";
        }
        if (!email.contains("@")) {
            return "Erro: e-mail inválido. ";
        }
        if (service.emailExiste(email)) {
            return "Erro: e-mail já cadastrado. ";
        }
        if (service.digitosTelefone(telefone)) {
            return "Erro: telefone não contém a quantidade de digitos permitida";
        }
        Cliente cliente = service.inserir(nome.strip(), email.strip(), telefone.strip(), cidade.strip());
        return "Cliente cadastrado com sucesso. Id" + cliente.getId();
    }

    public String listar() {
        List<Cliente> clientes = service.buscarTodos();

        if (clientes.isEmpty()) {
            return "Nenhum cliente cadastrado.";
        }
        StringBuilder saida = new StringBuilder();
        System.out.printf("--- CLIENTES CADASTRADOS ---\n");
        System.out.printf("[%s] %-20s %-25s %-20s %s", "ID", "NOME", "EMAIL", "TELEFONE", "CIDADE\n");
        for (Cliente cliente : clientes) {
            saida.append(cliente).append("\n");
        }
        return saida.toString().strip();
    }

    public String buscaPorNome(String trecho) {
        if (trecho == null || trecho.isBlank()) {
            return "Erro: informe um texto para a busca.";
        }
        List<Cliente> encontrados = service.buscarPorNome(trecho.strip());
        if (encontrados.isEmpty()) {
            return "nenhum cliente encontrado com o nome informado.";
        }
        StringBuilder saida = new StringBuilder("--- RESULTADO DA BUSCA ---\n");
        for (Cliente cliente : encontrados) {
            saida.append(cliente).append("\n");
        }
        return saida.toString().strip();
    }

    public String atualizar(int id, String nome, String email, String telefone, String cidade) {
        if (service.buscarPorId(id) == null) {
            return "Erro: não existe cliente com o id" + id + ".";
        }
        if (nome.isBlank()) {
            return "Erro: o nome é obrigatório";
        }
        service.atualizar(id, nome.strip(), email.strip(), telefone.strip(), cidade.strip());
        return "Cliente atualizado com sucesso.";
    }

    public String remover(int id) {
        boolean removido = service.remover(id);
        if (!removido) {
            return "Erro: não existe cliente com o id " + id + ".";
        }
        return "Cliente removido com sucesso.";
    }

    public Cliente buscarPorId(int id) {
        return service.buscarPorId(id);
    }

    public String ordenarNome() {
        List<Cliente> clientes = service.nomeOrdem();

        if (clientes.isEmpty()) {
            return "Nenhum cliente cadastrado";
        }
        StringBuilder saida = new StringBuilder();
        saida.append("--- Clientes em ordem ---\n");
        for (Cliente cliente : clientes) {
            saida.append(cliente).append("\n");
        }
        return saida.toString().strip();
    }

    public int totalClientes() {
        return service.contar();
    }

    public String buscaPorEmail(String trechoEmail) {
        if (trechoEmail == null || trechoEmail.isBlank()) {
            return "Erro: informe um e-mail para busca.";
        }
        List<Cliente> encontrou = service.buscarPorEmail(trechoEmail.strip());
        if (encontrou.isEmpty()) {
            return "nenhum cliente encontrado com o email informado. ";
        }
        StringBuilder sai = new StringBuilder("--- RESULTADO E-MAIL ---\n");
        for (Cliente cliente : encontrou) {
            sai.append(cliente).append("\n");
        }
        return sai.toString().strip();

    }

    public String verificaAtivo(int id) {
        if (service.buscarPorId(id) != null) {

            if (service.buscarPorId(id).isAtivo()) {
                return "Cliente Ativo";
            }
            return "Cliente Desativado";
        }
        return "Cliente Não encontrado";
    }
}