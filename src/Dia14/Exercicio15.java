package Dia14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> nomes = new ArrayList<>();
String maiorNome = "";

        for (int i = 1; i <= 5; i++) {
            System.out.println("digite um nome");
            String nome = scanner.nextLine();
            nomes.add(nome);
        }
        for (int i = 0; i < nomes.size(); i++) {
            String nomeAtual = nomes.get(i) ;
           if (nomeAtual.length()>maiorNome.length()){
               maiorNome=nomeAtual;
                }
            }
        System.out.println("maior nome :"+maiorNome);
        }
    }
