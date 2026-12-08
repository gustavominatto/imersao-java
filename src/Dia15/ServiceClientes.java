package Dia15;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class ServiceClientes {

    private final List<Cliente> clientes = new ArrayList<>() ;
    private int proximoId = 1;

    Path caminho = Path.of("cliente.txt");

    public void salvarClientes () throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Cliente cliente : clientes){
      String linha =  cliente.getId()+";"+cliente.getNome()+";"+cliente.getEmail()+";"+cliente.getTelefone()+";"+cliente.getCidade()+";"+cliente.isAtivo();
      linhas.add(linha);
        }
        Files.write(caminho, linhas);
    }

    public void carregarClientes ()throws IOException{
        if (!Files.exists(caminho)){
            return;
        }
        List<String>linhas = Files.readAllLines(caminho);
        for (String linha : linhas){
            String [] dados = linha.split(";");
            int id = Integer.parseInt(dados[0]);
           String nome = dados[1];
           String email = dados[2];
           String telefone = dados[3];
           String cidade = dados [4];
           boolean ativo = Boolean.parseBoolean(dados [5]);

           Cliente cliente = new Cliente (id,nome,email,telefone,cidade);
            cliente.setAtivo(ativo);
           clientes.add(cliente);
            if (id >= proximoId) {
proximoId = id+1;
}
        }
    }

    private int indiceDe(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public List<Cliente> buscarTodos() {
    List<Cliente> ativos = new ArrayList<>();

            for (Cliente cliente : clientes) {
                if (cliente.isAtivo()) {
                    ativos.add(cliente);
                }
            }
            return ativos;
    }

            public Cliente buscarPorId(int id) {
                int indice = indiceDe(id);
                if (indice == -1) {
                    return null;
                }
                return clientes.get(indice);
            }

    public List<Cliente> buscarPorNome(String trecho) {
        List<Cliente> encontrados = new ArrayList<>();
        String alvo = trecho.toLowerCase();

        for (Cliente cliente : clientes) {
            if (cliente.getNome().toLowerCase().contains(alvo)) {
                encontrados.add(cliente);
            }
        }
        return encontrados;
    }

    public Cliente inserir(String nome, String email, String telefone, String cidade) {
        Cliente cliente = new Cliente(proximoId, nome, email, telefone, cidade);
        clientes.add(cliente);
        proximoId++;
        return cliente;
    }

    public boolean atualizar(int id, String nome, String email, String telefone, String cidade) {
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            return false;
        }
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setCidade(cidade);
        return true;
    }

    public boolean remover(int id) {
        int indice = indiceDe(id);
        if (indice == -1) {
            return false;
        }
        clientes.get(indice).setAtivo(false);
        return true;
    }

    public int contar() {
        return clientes.size();
    }

    public boolean emailExiste(String email) {
        for (Cliente cliente : clientes) {
            if (email.equalsIgnoreCase(cliente.getEmail())) {
                return true;
            }
        }
        return false;
    }

    public boolean digitosTelefone(String telefone) {
        if (telefone.length() != 10 && telefone.length() != 11) {
            return true;
        }
        for (int i = 0; i < telefone.length(); i++) {
            boolean ehNum = !Character.isDigit(telefone.charAt(i));
            if (ehNum) {
                return true;
            }
        }
        return false;
    }

    public List<Cliente> nomeOrdem() {
        List<Cliente> nomePorOrdem = new ArrayList<>(clientes);
        nomePorOrdem.sort(Comparator.comparing(Cliente::getNome));
        return nomePorOrdem;

    }

    public List<Cliente> buscarPorEmail(String trechoEmail) {
        List<Cliente> encontrou = new ArrayList<>();
        String achado = trechoEmail.toLowerCase();

        for (Cliente cliente : clientes) {
            if (cliente.getEmail().toLowerCase().contains(achado)) {
                encontrou.add(cliente);
            }
        }
        return encontrou;
    }

}