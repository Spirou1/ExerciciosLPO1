import java.util.ArrayList;
import java.util.List;    

public class Aluno extends Pessoa {

    private List<Disciplina> disciplinasMatriculadas;
    private String curso;
    private String matricula;
    private int periodo;

    public Aluno(String nome, String endereco, int idade, String curso, String matricula, int periodo) { 
        super(nome, endereco, idade);

        this.curso = curso;
        this.matricula = matricula;
        this.periodo = periodo;
        this.disciplinasMatriculadas = new ArrayList<>();
    }

    public List<Disciplina> getDisciplinasMatriculadas() {
        return new ArrayList<>(this.disciplinasMatriculadas);
    }

    public String getCurso() {
        return this.curso;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public int getPeriodo() {
        return this.periodo;
    }


    public void matricularDisciplina(Disciplina disciplina) {
        
        if (disciplina != null && !this.disciplinasMatriculadas.contains(disciplina)) {
            this.disciplinasMatriculadas.add(disciplina);
            System.out.println(this.nome + " matriculado(a) na disciplina: " + disciplina.getNome());
        } else if (disciplina != null) {
            System.out.println(this.nome + " já está matriculado(a) na disciplina: " + disciplina.getNome());
        } else {
            System.out.println("Não é possível matricular em uma disciplina nula.");
        }
    }
}