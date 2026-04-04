package fiapbank.service;

import fiapbank.model.Conta;
import java.util.Scanner;

public class ContaService {
  private final Scanner scanner;
  private final Conta contaCliente;

  public ContaService(Conta contaCliente, Scanner scanner) {
    this.contaCliente = contaCliente;
    this.scanner = scanner;
  }

  public void consultarSaldo() {
    System.out.printf("Saldo: R$ %.2f%n", contaCliente.verSaldo());
  }

  public void depositar() {
    System.out.println("Qual vai ser o valor do deposito?");
    double valorDeposito = lerValorMonetario();

    if (!contaCliente.depositar(valorDeposito)) {
      System.out.println("Valor invalido para deposito.");
      return;
    }

    System.out.printf("Saldo atual: R$ %.2f%n", contaCliente.verSaldo());
  }

  public void sacar() {
    System.out.println("Qual e o valor do saque?");
    double valorSaque = lerValorMonetario();

    if (valorSaque <= 0) {
      System.out.println("Erro: valor do saque invalido.");
      return;
    }

    if (!contaCliente.sacar(valorSaque)) {
      System.out.println("Erro: saldo insuficiente.");
      return;
    }

    System.out.printf("Saldo atual: R$ %.2f%n", contaCliente.verSaldo());
  }

  private double lerValorMonetario() {
    while (true) {
      if (scanner.hasNextDouble()) {
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
      }

      System.out.println("Entrada invalida. Digite um valor numerico.");
      scanner.nextLine();
    }
  }
}
