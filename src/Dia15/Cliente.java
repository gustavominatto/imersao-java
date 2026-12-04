package Dia15;

public class Cliente {

    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cidade;
    private boolean ativo;

    public Cliente(int id, String nome, String email, String telefone, String cidade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
        this.ativo =true;
    }

    public int getId() {

        return id;
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCidade() {
        return cidade;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String toString()
    {
        return String.format("[%d] %-20s %-25s %-20s %s ", id,nome, email,telefone,cidade);
    }
    public boolean isAtivo(){
        return ativo;
    }
    public void setAtivo(boolean ativo){
         this.ativo = ativo;
    }
}


