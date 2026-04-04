package fiapbank;

import fiapbank.model.Cliente;
import fiapbank.model.Conta;
import fiapbank.service.AutenticacaoService;
import fiapbank.service.ContaService;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Qual e o seu nome?");
    String nome = scanner.nextLine();

    AutenticacaoService autenticacao = new AutenticacaoService(scanner);
    String senha = autenticacao.cadastrarSenha();

    Cliente cliente = new Cliente(nome, senha);
    Conta conta = new Conta(cliente);
    ContaService contaService = new ContaService(conta, scanner);

    if (!autenticacao.autenticar(cliente)) {
      System.out.println("ACESSO BLOQUEADO");
      scanner.close();
      return;
    }

    boolean executando = true;
    while (executando) {
      Menu.mostrar();
      int opcao = lerOpcao(scanner);

      switch (opcao) {
        case 1:
          contaService.consultarSaldo();
          break;
        case 2:
          contaService.depositar();
          break;
        case 3:
          contaService.sacar();
          break;
        case 4:
          System.out.println("O FIAP Bank agradece sua preferencia!");
          executando = false;
          break;
        default:
          System.out.println("Opcao invalida.");
      }
    }

    scanner.close();
  }

  private static int lerOpcao(Scanner scanner) {
    while (true) {
      System.out.println("Escolha uma opcao:");
      if (scanner.hasNextInt()) {
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
      }

      System.out.println("Entrada invalida. Digite um numero.");
      scanner.nextLine();
    }
  }

  static class Menu {
    public static void mostrar() {
      System.out.println("\n=== FIAP BANK ===");
      System.out.println("1 - Consultar o saldo atual");
      System.out.println("2 - Fazer deposito");
      System.out.println("3 - Fazer saque");
      System.out.println("4 - Sair");
    }
  }
}
