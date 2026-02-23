public class Pessoa {
  private String nome;
  private Integer idade;
  private String sexo;

  public Pessoa (String nome, Integer idade, String sexo) {
    this.nome = nome;
    this.idade = idade;
    this.sexo = sexo;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public Integer getIdade() {
    return idade;
  }

  public void setIdade(Integer idade) {
    this.idade = idade;
  }

  public String getSexo() {
    return sexo;
  }

  public void setSexo(String sexo) {
    this.sexo = sexo;
  }

  public void maiorIdade() {
    if (idade >= 18) {
      System.out.println("Sim!");
    } else {
      System.out.println("Não!");
    }
  }

  public String toString() {
    return "Me chamo " + nome + ", tenho " + idade + " anos e sou do sexo " + (sexo.equals("M") ? "Masculino" : "Feminino") + ".";
  }
 }
