package fiapbank;

import fiapbank.model.Cliente;
import fiapbank.model.Conta;
import fiapbank.service.AutenticacaoService;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TestRunner {
  public static void main(String[] args) {
    int total = 0;
    int aprovados = 0;

    total++;
    aprovados += executarTeste("senha forte e aceita", TestRunner::testarSenhaValida);

    total++;
    aprovados += executarTeste("senha fraca e rejeitada", TestRunner::testarSenhaInvalida);

    total++;
    aprovados += executarTeste("deposito soma saldo", TestRunner::testarDeposito);

    total++;
    aprovados += executarTeste("saque reduz saldo", TestRunner::testarSaque);

    total++;
    aprovados += executarTeste("saque acima do saldo falha", TestRunner::testarSaqueSemSaldo);

    total++;
    aprovados += executarTeste("autenticacao aprova senha correta", TestRunner::testarAutenticacaoComSucesso);

    total++;
    aprovados += executarTeste("autenticacao bloqueia apos tres erros", TestRunner::testarAutenticacaoComFalha);

    System.out.printf("%nResultado: %d/%d testes aprovados.%n", aprovados, total);
    if (aprovados != total) {
      System.exit(1);
    }
  }

  private static int executarTeste(String nome, Runnable teste) {
    try {
      teste.run();
      System.out.println("[OK] " + nome);
      return 1;
    } catch (RuntimeException ex) {
      System.out.println("[FALHOU] " + nome + " -> " + ex.getMessage());
      return 0;
    }
  }

  private static void testarSenhaValida() {
    if (!Cliente.senhaValida("Senha@123")) {
      throw new IllegalStateException("A senha forte deveria ser valida.");
    }
  }

  private static void testarSenhaInvalida() {
    if (Cliente.senhaValida("senha123")) {
      throw new IllegalStateException("A senha fraca nao deveria ser valida.");
    }
  }

  private static void testarDeposito() {
    Conta conta = novaConta();
    boolean depositou = conta.depositar(150.0);
    if (!depositou || conta.verSaldo() != 150.0) {
      throw new IllegalStateException("Deposito nao atualizou o saldo corretamente.");
    }
  }

  private static void testarSaque() {
    Conta conta = novaConta();
    conta.depositar(200.0);
    boolean sacou = conta.sacar(50.0);
    if (!sacou || conta.verSaldo() != 150.0) {
      throw new IllegalStateException("Saque nao atualizou o saldo corretamente.");
    }
  }

  private static void testarSaqueSemSaldo() {
    Conta conta = novaConta();
    conta.depositar(40.0);
    boolean sacou = conta.sacar(50.0);
    if (sacou || conta.verSaldo() != 40.0) {
      throw new IllegalStateException("O saque indevido deveria falhar sem alterar o saldo.");
    }
  }

  private static void testarAutenticacaoComSucesso() {
    Cliente cliente = new Cliente("Maria Silva", "Senha@123");
    Scanner scanner = scannerComConteudo("Senha@123\n");
    AutenticacaoService autenticacao = new AutenticacaoService(scanner);
    if (!autenticacao.autenticar(cliente)) {
      throw new IllegalStateException("A autenticacao deveria aprovar a senha correta.");
    }
  }

  private static void testarAutenticacaoComFalha() {
    Cliente cliente = new Cliente("Maria Silva", "Senha@123");
    Scanner scanner = scannerComConteudo("errada\noutra\n123\n");
    AutenticacaoService autenticacao = new AutenticacaoService(scanner);
    if (autenticacao.autenticar(cliente)) {
      throw new IllegalStateException("A autenticacao deveria bloquear apos tres erros.");
    }
  }

  private static Conta novaConta() {
    Cliente cliente = new Cliente("Maria Silva", "Senha@123");
    return new Conta(cliente);
  }

  private static Scanner scannerComConteudo(String conteudo) {
    ByteArrayInputStream entrada =
        new ByteArrayInputStream(conteudo.getBytes(StandardCharsets.UTF_8));
    return new Scanner(entrada, StandardCharsets.UTF_8);
  }
}
