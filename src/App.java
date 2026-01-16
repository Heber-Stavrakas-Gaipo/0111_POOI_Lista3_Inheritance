import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        @SuppressWarnings("resource")
        Scanner reader = new Scanner(System.in);
        Professor professor = null;
        Modalidade modalidade = null;
        Turma turma = null;
        ArrayList<Curso> curso = new ArrayList<>();
        Curso cursoN = null;
        int option = 0;
        int posicaoCurso = 0;
        int posicaoTurma = 0;
        int controller = 0;
        String address = "";
        String descricao = "";
        int horarioInicio = 0;
        int horarioFim = 0;
        String professorNome = "";
        String alunoNome = "";
        String titulacaoMaxima = "";
        String graduacao = "";
        int quantVagas = 0;
        int matricula = 0;
        String cpf = "";

        do {
            System.out.println("==== Universidade do Estado de Minas Gerais ====");
            System.out.println("1 - Adicionar curso");
            System.out.println("2 - Adicionar turma no curso");
            System.out.println("3 - Excluir turma do curso");
            System.out.println("4 - Adicionar aluno na turma");
            System.out.println("5 - Adicionar modalidade na turma");
            System.out.println("6 - Imprimir 1 curso");
            System.out.println("7 - Imprimir 1 turma");
            System.out.println("0 - Sair");
            System.out.print("Digite uma opcao: ");
            option = reader.nextInt();
            reader.nextLine();

            switch (option) {
                case 1: {
                    do {
                        System.out.print("Digite o nome do curso: ");
                        address = reader.nextLine();
                        cursoN = new Curso(address);
                        turma = new Turma();
                        System.out.print("Descreva a disciplina da turma: ");
                        descricao = reader.nextLine();
                        System.out.print("Qual o horario de inicio da disciplina: ");
                        horarioInicio = reader.nextInt();
                        reader.nextLine();
                        System.out.print("Qual o horario de fim da disciplina: ");
                        horarioFim = reader.nextInt();
                        reader.nextLine();
                        modalidade = new Modalidade(descricao, horarioInicio, horarioFim);
                        System.out.print("Digite o nome do professor da disciplina: ");
                        professorNome = reader.nextLine();
                        System.out.print("Digite a titulacao maxima do professor " + professorNome + ": ");
                        titulacaoMaxima = reader.nextLine();
                        System.out.print("Digite a graduacao do professor " + professorNome + ": ");
                        graduacao = reader.nextLine();
                        professor = new Professor(professorNome, titulacaoMaxima, graduacao);
                        modalidade.setProfessor(professor);
                        System.out.print("Digite a quantidade de vagas da disciplina: ");
                        quantVagas = reader.nextInt();
                        reader.nextLine();
                        modalidade.setQuantVagas(quantVagas);
                        turma.insereModalidade(modalidade);
                        cursoN.insereTurma(turma);
                        curso.add(cursoN);
                        for (int i = 0; i < quantVagas; i++) {
                            System.out.println("==== VAGA " + (i + 1) + " ====");
                            System.out.print("Digite a matricula do aluno: ");
                            matricula = reader.nextInt();
                            reader.nextLine();
                            Aluno aluno = new Aluno(matricula);
                            System.out.print("Digite o nome do aluno: ");
                            alunoNome = reader.nextLine();
                            aluno.setNome(alunoNome);
                            System.out.print("Digite o CPF do aluno: ");
                            cpf = reader.nextLine();
                            aluno.setCpf(cpf);
                            turma.insereAluno(aluno);
                            if (i == (quantVagas - 1)) {
                                System.out.println("Numero maximo de vagas atingido!");
                                break;
                            }
                            System.out.println("Deseja inserir mais um aluno(a)?\n1 - SIM;\n2 - NAO;");
                            option = reader.nextInt();
                            reader.nextLine();
                            if (option != 1) {
                                break;
                            }
                        }
                        System.out.println("Desejar adicionar mais um curso?\n1 - SIM;\n2 - NAO;");
                        option = reader.nextInt();
                        reader.nextLine();
                    } while (option != 2);
                }
                    break;
                case 2: {
                    if (curso.isEmpty()) {
                        System.out.println("Crie um curso antes de adicionar uma turma!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        c.imprimeCurso();
                        System.out.println("\n");
                        controller++;
                    }
                    System.out.print("Digite o numero do curso: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    do {
                        turma = new Turma();
                        System.out.print("Descreva a disciplina da turma: ");
                        descricao = reader.nextLine();
                        System.out.print("Qual o horario de inicio da disciplina: ");
                        horarioInicio = reader.nextInt();
                        reader.nextLine();
                        System.out.print("Qual o horario de fim da disciplina: ");
                        horarioFim = reader.nextInt();
                        reader.nextLine();
                        modalidade = new Modalidade(descricao, horarioInicio, horarioFim);
                        System.out.print("Digite o nome do professor da disciplina: ");
                        professorNome = reader.nextLine();
                        System.out.print("Digite a titulacao maxima do professor " + professorNome + ": ");
                        titulacaoMaxima = reader.nextLine();
                        System.out.print("Digite a graduacao do professor " + professorNome + ": ");
                        graduacao = reader.nextLine();
                        professor = new Professor(professorNome, titulacaoMaxima, graduacao);
                        modalidade.setProfessor(professor);
                        System.out.print("Digite a quantidade de vagas da disciplina: ");
                        quantVagas = reader.nextInt();
                        reader.nextLine();
                        modalidade.setQuantVagas(quantVagas);
                        turma.insereModalidade(modalidade);
                        for (int i = 0; i < quantVagas; i++) {
                            System.out.println("==== VAGA " + (i + 1) + " ====");
                            System.out.print("Digite a matricula do aluno: ");
                            matricula = reader.nextInt();
                            reader.nextLine();
                            Aluno aluno = new Aluno(matricula);
                            System.out.print("Digite o nome do aluno: ");
                            alunoNome = reader.nextLine();
                            aluno.setNome(alunoNome);
                            System.out.print("Digite o CPF do aluno: ");
                            cpf = reader.nextLine();
                            aluno.setCpf(cpf);
                            turma.insereAluno(aluno);
                            if (i == (quantVagas - 1)) {
                                System.out.println("Numero maximo de vagas atingido!");
                                break;
                            }
                            System.out.println("Deseja inserir mais um aluno(a)?\n1 - SIM;\n2 - NAO;");
                            option = reader.nextInt();
                            reader.nextLine();
                            if (option != 1) {
                                break;
                            }
                        }
                        curso.get(posicaoCurso).insereTurma(turma);
                        System.out.println("Desejar adicionar mais uma turma no curso?\n1 - SIM;\n2 - NAO;");
                        option = reader.nextInt();
                        reader.nextLine();
                    } while (option != 2);
                }
                    break;
                case 3: {
                    if (curso.isEmpty()) {
                        System.out.println("Sem turmas para excluir!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        c.imprimeCurso();
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero do curso: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    if (curso.get(posicaoCurso).getTurmas().isEmpty()) {
                        System.out.println("Este curso nao possui turmas para excluir!");
                        break;
                    }
                    do {
                        controller = 0;
                        for (Turma t : curso.get(posicaoCurso).getTurmas()) {
                            System.out.print(controller + " - ");
                            t.imprimeTurma();
                            System.out.println();
                            controller++;
                        }
                        System.out.print("Digite o numero da turma que deseja excluir: ");
                        posicaoTurma = reader.nextInt();
                        reader.nextLine();
                        if (posicaoTurma < 0 || posicaoTurma >= curso.get(posicaoCurso).getTurmas().size()) {
                            System.out.println("Numero da turma invalido!");
                            break;
                        }
                        curso.get(posicaoCurso).excluirTurma(posicaoTurma);
                        System.out.println("Desejar excluir mais uma turma?\n1 - SIM;\n2 - NAO;");
                        option = reader.nextInt();
                        reader.nextLine();
                    } while (option != 2);
                }
                    break;
                case 4: {
                    if (curso.isEmpty()) {
                        System.out.println("Sem turmas para incluir aluno!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        c.imprimeCurso();
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero do curso: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    if (curso.get(posicaoCurso).getTurmas().isEmpty()) {
                        System.out.println("Este curso nao possui turmas para incluir aluno!");
                        break;
                    }
                    controller = 0;
                    for (Turma t : curso.get(posicaoCurso).getTurmas()) {
                        System.out.print(controller + " - ");
                        t.imprimeTurma();
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero da turma que deseja incluir aluno: ");
                    posicaoTurma = reader.nextInt();
                    reader.nextLine();
                    if (posicaoTurma < 0 || posicaoTurma >= curso.get(posicaoCurso).getTurmas().size()) {
                        System.out.println("Numero da turma invalido!");
                        break;
                    }
                    
                    // Check if turma is already full
                    Turma turmaSelecionada = curso.get(posicaoCurso).getTurmas().get(posicaoTurma);
                    int totalVagas = 0;
                    for (Modalidade mod : turmaSelecionada.getModalidades()) {
                        totalVagas += mod.getQuantVagas();
                    }
                    int alunosAtuais = turmaSelecionada.getAlunos().size();
                    
                    do {
                        if (alunosAtuais >= totalVagas) {
                            System.out.println("Turma ja esta com o numero maximo de vagas preenchidas (" + totalVagas + " vagas)!");
                            break;
                        }
                        
                        System.out.print("Digite a matricula do aluno: ");
                        matricula = reader.nextInt();
                        reader.nextLine();
                        Aluno aluno = new Aluno(matricula);
                        System.out.print("Digite o nome do aluno: ");
                        alunoNome = reader.nextLine();
                        aluno.setNome(alunoNome);
                        System.out.print("Digite o CPF do aluno: ");
                        cpf = reader.nextLine();
                        aluno.setCpf(cpf);
                        curso.get(posicaoCurso).getTurmas().get(posicaoTurma).insereAluno(aluno);
                        alunosAtuais++; // Update counter after adding student
                        
                        if (alunosAtuais >= totalVagas) {
                            System.out.println("Numero maximo de vagas atingido para esta turma!");
                            break;
                        }
                        
                        System.out.println("Desejar adicionar mais um aluno na turma?\n1 - SIM;\n2 - NAO;");
                        option = reader.nextInt();
                        reader.nextLine();
                    } while (option != 2);
                }
                    break;
                case 5: {
                    if (curso.isEmpty()) {
                        System.out.println("Sem cursos para incluir modalidade!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        c.imprimeCurso();
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero do curso: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    if (curso.get(posicaoCurso).getTurmas().isEmpty()) {
                        System.out.println("Este curso nao possui turmas para incluir modalidade!");
                        break;
                    }
                    controller = 0;
                    for (Turma t : curso.get(posicaoCurso).getTurmas()) {
                        System.out.print(controller + " - ");
                        t.imprimeTurma();
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero da turma que deseja incluir modalidade: ");
                    posicaoTurma = reader.nextInt();
                    reader.nextLine();
                    if (posicaoTurma < 0 || posicaoTurma >= curso.get(posicaoCurso).getTurmas().size()) {
                        System.out.println("Numero da turma invalido!");
                        break;
                    }
                    do {
                        System.out.print("Descreva a disciplina da turma: ");
                        descricao = reader.nextLine();
                        System.out.print("Qual o horario de inicio da disciplina: ");
                        horarioInicio = reader.nextInt();
                        reader.nextLine();
                        System.out.print("Qual o horario de fim da disciplina: ");
                        horarioFim = reader.nextInt();
                        reader.nextLine();
                        modalidade = new Modalidade(descricao, horarioInicio, horarioFim);
                        System.out.print("Digite o nome do professor da disciplina: ");
                        professorNome = reader.nextLine();
                        System.out.print("Digite a titulacao maxima do professor " + professorNome + ": ");
                        titulacaoMaxima = reader.nextLine();
                        System.out.print("Digite a graduacao do professor " + professorNome + ": ");
                        graduacao = reader.nextLine();
                        professor = new Professor(professorNome, titulacaoMaxima, graduacao);
                        modalidade.setProfessor(professor);
                        System.out.print("Digite a quantidade de vagas da disciplina: ");
                        quantVagas = reader.nextInt();
                        reader.nextLine();
                        modalidade.setQuantVagas(quantVagas);
                        curso.get(posicaoCurso).getTurmas().get(posicaoTurma).insereModalidade(modalidade);
                        System.out.println("Desejar adicionar mais uma modalidade na turma?\n1 - SIM;\n2 - NAO;");
                        option = reader.nextInt();
                        reader.nextLine();
                    } while (option != 2);
                }
                    break;
                case 6: {
                    if (curso.isEmpty()) {
                        System.out.println("Sem cursos para imprimir!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        System.out.println(c.getEndereco());
                        System.out.println("\n");
                        controller++;
                    }
                    System.out.print("Digite o numero do curso que deseja imprimir: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    curso.get(posicaoCurso).imprimeCurso();
                }
                    break;
                case 7: {
                    if (curso.isEmpty()) {
                        System.out.println("Sem turmas para imprimir!");
                        break;
                    }
                    controller = 0;
                    for (Curso c : curso) {
                        System.out.print(controller + " - ");
                        System.out.println(c.getEndereco());
                        controller++;
                    }
                    System.out.print("Digite o numero do curso: ");
                    posicaoCurso = reader.nextInt();
                    reader.nextLine();
                    if (posicaoCurso < 0 || posicaoCurso >= curso.size()) {
                        System.out.println("Numero do curso invalido!");
                        break;
                    }
                    if (curso.get(posicaoCurso).getTurmas().isEmpty()) {
                        System.out.println("Este curso nao possui turmas para imprimir!");
                        break;
                    }
                    controller = 0;
                    for (Turma t : curso.get(posicaoCurso).getTurmas()) {
                        System.out.print(controller + " - ");
                        for (Modalidade m : t.getModalidades()) {
                            System.out.print(m.getDescricao() + " ");
                        }
                        System.out.println();
                        controller++;
                    }
                    System.out.print("Digite o numero da turma que deseja imprimir: ");
                    posicaoTurma = reader.nextInt();
                    reader.nextLine();
                    if (posicaoTurma < 0 || posicaoTurma >= curso.get(posicaoCurso).getTurmas().size()) {
                        System.out.println("Numero da turma invalido!");
                        break;
                    }
                    curso.get(posicaoCurso).getTurmas().get(posicaoTurma).imprimeTurma();
                }
                    break;
                default:
                    break;
            }
        } while (option != 0);
    }
}
