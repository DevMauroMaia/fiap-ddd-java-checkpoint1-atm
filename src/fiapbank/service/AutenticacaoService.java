package fiapbank.service;

import fiapbank.model.Cliente;
import java.util.Scanner;

public class AutenticacaoService {
  private final Scanner scanner;

  public AutenticacaoService(Scanner scanner) {
    this.scanner = scanner;
  }

  public String cadastrarSenha() {
    while (true) {
      System.out.println("Digite a sua senha:");
      System.out.println("A senha deve ter no minimo 8 caracteres, incluindo letra maiuscula,");
      System.out.println("letra minuscula, numero e caractere especial.");

      String senha = scanner.nextLine();
      if (Cliente.senhaValida(senha)) {
        return senha;
      }

      System.out.println("Senha fraca. Tente novamente.");
    }
  }

  public boolean autenticar(Cliente cliente) {
    int tentativas = 0;
    while (tentativas < 3) {
      System.out.println("Digite a sua senha:");
      String senha = scanner.nextLine();
      if (cliente.verificarSenha(senha)) {
        return true;
      }

      tentativas++;
      System.out.println("Senha incorreta.");
    }

    return false;
  }
}
