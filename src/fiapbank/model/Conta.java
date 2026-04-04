package fiapbank.model;

public class Conta {
  private double saldo;
  private final Cliente titular;

  public Conta(Cliente titular) {
    if (titular == null) {
      throw new IllegalArgumentException("Titular e obrigatorio.");
    }
    this.titular = titular;
    this.saldo = 0;
  }

  public double verSaldo() {
    return saldo;
  }

  public Cliente verTitular() {
    return titular;
  }

  public boolean depositar(double valorDeposito) {
    if (valorDeposito <= 0) {
      return false;
    }

    saldo += valorDeposito;
    return true;
  }

  public boolean sacar(double valorSaque) {
    if (valorSaque <= 0 || valorSaque > saldo) {
      return false;
    }

    saldo -= valorSaque;
    return true;
  }
}
