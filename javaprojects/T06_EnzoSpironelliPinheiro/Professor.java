import java.util.ArrayList;
import java.util.List;  

public class Professor extends Pessoa {
    private List<Disciplina> disciplinasMinistradas;
    private String curso; 
    private double salario;

    public Professor(String nome, String endereco, int idade, double salario, String curso) {
        super(nome, endereco, idade);

        
        this.disciplinasMinistradas = new ArrayList<Disciplina>();
        this.curso = curso;
        this.salario = salario;
    }

    public void adicionarDisciplinaMinistrada(Disciplina disciplina) {
        if (disciplina != null && !this.disciplinasMinistradas.contains(disciplina)) {
            this.disciplinasMinistradas.add(disciplina);
            System.out.println("Disciplina adicionada.");
        } else if (disciplina != null) {
            System.out.println("Este professor já ministra essa disciplina.");
        }
    }

    public double getSalario() {
        return this.salario;
    }

    public String getCurso() { // Se for departamento, renomeie para getDepartamento
        return this.curso;
    }

    public List<Disciplina> getDisciplinasMinistradas() {
        return new ArrayList<>(this.disciplinasMinistradas);
    }
}