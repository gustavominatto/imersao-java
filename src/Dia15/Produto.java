package Dia15;

public class Produto {

    private int id;
    private String nome;
    private String tipo;
    private double preco;
    private double peso;
    private int quantidade;
    private boolean ativos;

    public Produto(int id, String nome, String tipo, double preco, double peso, int quantidade){

        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
        this.peso = peso;
        this.quantidade = quantidade;
        this.ativos = true;


    }
    public int getId(){

        return id;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public double getPreco(){
        return preco;
    }
    public void setPreco(double preco){
        this.preco = preco;
    }
    public double getPeso(){
        return peso;
    }
    public void setPeso(double peso){
        this.peso = peso;
    }
    public int getQuantidade(){
        return quantidade;
    }
    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }
    public String toString()
    {
        return String.format("[%d] %15s %15s %15.2f %15.2f %15d ", id, nome, tipo, preco, peso, quantidade);
    }
    public boolean isAtivo(){
        return ativos;
    }
    public void setAtivo(boolean ativos){
        this.ativos = ativos;
    }
}
