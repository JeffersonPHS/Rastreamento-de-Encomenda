public class Encomenda {
    private int codigo;
    private String destinatario, endereco, status;


  public Encomenda(int codigo, String destinatario, String endereco, String status) {
      this.codigo = codigo;
      this.destinatario = destinatario;
      this.endereco = endereco;
      this.status = status;
  }

  public int getCodigo() {
      return codigo;
  }

  public void exibirInfo() {
      System.out.printf("Codigo: %d Destinatario: %s  Endereço: %s  Status: %s\n", codigo, destinatario, endereco, status);
  }

  public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }




}
