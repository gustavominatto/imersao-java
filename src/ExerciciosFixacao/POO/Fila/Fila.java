package ExerciciosFixacao.POO.Fila;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {
    public static void main(String[] args) {

        Queue<String> fila = new LinkedList<>() ;

        fila.add("Ana");//lançará uma exceção caso a fila esteja cheia.
        fila.offer("Bia");//retorna falso caso a fila esteja cheia
        fila.offer("Daniel");
        fila.offer("Rafaela");
        fila.offer("Gui");

        System.out.println(fila.peek());//retorna false se fila vazia
        System.out.println(fila.peek());//lança uma exceção quando fila vazia
        System.out.println(fila.element());


        //poll e remove -> obter proximo elemento da fila e remove!

        //diferença de comportamento ocorre, quando fia está vazia!
        System.out.println(fila.poll());//retorna false
        System.out.println(fila.remove());//lança uma exceção
        System.out.println(fila.poll());//retorna primeiro elemento da fila já removendo
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.poll());
        System.out.println(fila.remove());

        // fila.size(); quantos elementos tem na fila
        // fila.clear(); limpar fila
        //fila.isEmpty(); verificar se fila está vazia
        //fila.contains(...); verificar se tal objeto contem

    }
}
