package ExerciciosFixacao.POO.Jantar;

public class Jantar {
    public static void main(String[] args) {

        Comida c1 = new Comida("feijão", 0.191);
        Comida c2 = new Comida("Arroz", 0.304);
        //System.out.println(c1.nomeComida+" "+c1.pesoComida);

        Pessoa p = new Pessoa("João", 99.8);
        //System.out.println(p1.nomePessoa+" "+ p1.pesoPessoa);

        System.out.println(p.apresentar());
        p.comer(c1);

        System.out.println(p.apresentar());
        p.comer(c2);

        System.out.println(p.apresentar());
    }
}
