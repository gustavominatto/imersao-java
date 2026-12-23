package ExerciciosFixacao.POO.Pilha;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {
    public static void main(String[] args) {

        Deque<String> livros = new ArrayDeque<String>();

        livros.add("Um teste testado");
        livros.push("2 Teste");
        livros.push("3 Teste");
        livros.push("4 Teste");

        System.out.println(livros.peek());
        System.out.println(livros.element());

        System.out.println(livros.pop());//ultimo livro da pilha, no caso primeiro de cima para baixo
        System.out.println(livros.poll());// livro 3 teste
        System.out.println(livros.poll());//livro 2 teste
        System.out.println(livros.poll());//um teste testado
        System.out.println(livros.poll());//retorna null


        // fila.size(); quantos elementos tem na fila
        // fila.clear(); limpar fila
        //fila.isEmpty(); verificar se fila está vazia
        //fila.contains(...); verificar se tal objeto contem



    }
}
