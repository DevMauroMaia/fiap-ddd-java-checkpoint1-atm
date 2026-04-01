package fiapbank.model;

public class Cliente {
  private String nomeCliente; 



  public Cliente(String nomeCliente) {
    this.nomeCliente = nomeCliente.trim().replaceAll("\\s+", " ");
  }
}