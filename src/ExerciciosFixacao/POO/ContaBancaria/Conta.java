package ExerciciosFixacao.POO.ContaBancaria;

public class Conta {
    private int numeroConta;
    private double saldo;
    private String titular;

    public  Conta (int numeroConta, String titular){
        this.titular = titular;
        this.numeroConta = numeroConta;
    }

    public  Conta (int numeroConta, String titular, double depositoInicial){
       this.titular = titular;
       this.numeroConta = numeroConta;
       depositar(depositoInicial);
      }

      public void depositar(double depositoInicial){
        this.saldo += depositoInicial;
      }
    public void saque(double depositoInicial){
        this.saldo -= depositoInicial +5;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String toString() {
        return "Dados da conta : "+"\nConta: "+numeroConta+"\nTitular: "+titular+"\nSaldo: $"+saldo;
    }
}
