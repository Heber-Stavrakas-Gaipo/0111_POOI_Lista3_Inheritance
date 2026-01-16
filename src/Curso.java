import java.util.ArrayList;

public class Curso {
  private String endereco;
  private ArrayList<Turma> turmas;

  public Curso(String endereco){
    this.endereco = endereco;
    turmas = new ArrayList<>();
  }

  public void insereTurma(Turma turma){
    turmas.add(turma);
  }

  public void excluirTurma(int posicao){
    turmas.remove(posicao);
  }

  public void imprimeCurso(){
    System.out.println(endereco);
    for(Turma t: turmas){
      System.out.println("==== TURMA ====");
      t.imprimeTurma();
    }
  }

  public String getEndereco() {
    return endereco;
  }

  public void setEndereco(String endereco) {
    this.endereco = endereco;
  }

  public ArrayList<Turma> getTurmas() {
    return turmas;
  }

  public void setTurmas(ArrayList<Turma> turmas) {
    this.turmas = turmas;
  }

  
}
