package ExerciciosFixacao.POO.Fixacao;

public class Funcionario {

    String nome;
    double salarioBruto;
    double taxa ;
    double porcentagem;


    public double SalarioLiquido(){
     return salarioBruto - taxa;
   }
   public double aumentoSalarial(){
       double aumento = salarioBruto * (1+ porcentagem / 100) - salarioBruto;
return SalarioLiquido() + aumento;
   }
}
