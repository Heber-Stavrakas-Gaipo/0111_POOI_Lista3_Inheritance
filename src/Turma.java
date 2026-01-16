import java.util.ArrayList;

public class Turma {
  private ArrayList<Modalidade> modalidades;
  private ArrayList<Aluno> alunos;

  public Turma(){
    modalidades = new ArrayList<>();
    alunos = new ArrayList<>();
  }

  public void insereModalidade(Modalidade modalidade){
    modalidades.add(modalidade);
  }

  public void insereAluno(Aluno aluno){
    alunos.add(aluno);
  }

  public void excluirAluno(int posicao){
    alunos.remove(posicao);
  }
  
  public void imprimeTurma(){
    for(Modalidade m: modalidades){
      System.out.println(m.retornaModalidade());
    }

    for(Aluno a: alunos){
      System.out.println(a.retornaAluno());
    }
  }

  public ArrayList<Modalidade> getModalidades() {
    return modalidades;
  }

  public void setModalidades(ArrayList<Modalidade> modalidades) {
    this.modalidades = modalidades;
  }

  public ArrayList<Aluno> getAlunos() {
    return alunos;
  }

  public void setAlunos(ArrayList<Aluno> alunos) {
    this.alunos = alunos;
  }
}
