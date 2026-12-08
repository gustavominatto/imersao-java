package Dia15;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TesteArquivo {


    public static void main(String[] args) throws IOException {
/*Scanner scanner = new Scanner(System.in);

        System.out.println("escreva uma frase");
        String frase = scanner.nextLine();*/
          Path caminho = Path.of  ("texto.txt") ;
          /*Files.writeString(caminho, frase);*/

          /*String textoSalvo = Files.readString(caminho);
        System.out.println(textoSalvo);*/

        List<String> linhas = Files.readAllLines(caminho) ;
        for (String linha : linhas){
            String []dados = linha.split(";");
            System.out.println(dados[0]);
            System.out.println(dados[1]);
            System.out.println(dados[2]);
            System.out.println(dados[3]);


            System.out.println(linha);
        }

    }
}
