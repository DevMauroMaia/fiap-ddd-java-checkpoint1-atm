package fiapbank.model;

import java.util.regex.Pattern;

public class Cliente {
  private static final String REGEX_SENHA_FORTE =
      "^(?=.*[0-9])(?=.*[A-Z])(?=.*[a-z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";

  private final String nomeCliente;
  private final String senha;

  public Cliente(String nomeCliente, String senha) {
    String nomeTratado = nomeCliente == null ? "" : nomeCliente.trim().replaceAll("\\s+", " ");
    if (nomeTratado.isEmpty()) {
      throw new IllegalArgumentException("Nome do cliente e obrigatorio.");
    }
    if (!senhaValida(senha)) {
      throw new IllegalArgumentException("Senha invalida.");
    }

    this.nomeCliente = nomeTratado;
    this.senha = senha;
  }

  public String getPrimeiroNome() {
    String[] nomePartes = nomeCliente.split(" ");
    return nomePartes[0];
  }

  public String getNomeCompleto() {
    return nomeCliente;
  }

  public boolean verificarSenha(String senhaDigitada) {
    return this.senha.equals(senhaDigitada);
  }

  public static boolean senhaValida(String senha) {
    return senha != null && Pattern.matches(REGEX_SENHA_FORTE, senha);
  }
}
