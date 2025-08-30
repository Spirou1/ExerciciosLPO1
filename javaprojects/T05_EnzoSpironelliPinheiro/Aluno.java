
public class Aluno {
    private String nome, curso, matricula, endereco;
    private String[] disciplinasMatriculadas = new String[10];
    private int periodo, idade, quantidadeDisciplinasPermitidas;

    public Aluno(String nome, int idade, String curso, String matricula, int periodo, String endereco, String[] disciplinasMatriculadas)  {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
        this.periodo = periodo;
        this.endereco = endereco;
        this.disciplinasMatriculadas = disciplinasMatriculadas;
    }


    
    public Aluno(String nome, String matricula, String curso, int periodo, int idade, int quantidadeDisciplinasPermitidas) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.periodo = periodo;
        this.idade = idade;
        this.quantidadeDisciplinasPermitidas = quantidadeDisciplinasPermitidas; // <- faltava isso
        this.disciplinasMatriculadas = new String[quantidadeDisciplinasPermitidas];
    }
    


    //GETTERS
    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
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

    public String getEndereco() {
        return this.endereco;
    }

    public String[] getDisciplinasMatriculadas() {
        return this.disciplinasMatriculadas;
    }

    public int getQuantidadeDisciplinasPermitidas() {
        return this.quantidadeDisciplinasPermitidas;
    }

    //SETTERS
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setDisciplinasMatriculadas(String[] disciplinasMatriculadas) {
        this.disciplinasMatriculadas = disciplinasMatriculadas;
    }

    public void setQuantidadeDisciplinasPermitidas(int quantidadeDisciplinasPermitidas) {
        this.quantidadeDisciplinasPermitidas = quantidadeDisciplinasPermitidas;
    }

    //METODOS
    String fazMatricula(String disciplina) {
        if (quantidadeDisciplinasPermitidas == 0) {
            return "Este aluno não pode ser matriculado em nenhuma disciplina, por favor, fale com a secretária.";
        } 

        int contador = 0;
        for (int i = 0; i < disciplinasMatriculadas.length; i++) {
            if (disciplinasMatriculadas[i] != null) {
                contador++;
            }
        }

        if (contador >= quantidadeDisciplinasPermitidas) {
            return "Quantidade de disciplinas excedida. O limite de disciplinas para este aluno é de " +quantidadeDisciplinasPermitidas + ".";
        }

        for (int i = 0; i < disciplinasMatriculadas.length; i++) {
            if (disciplinasMatriculadas[i] == null) {
                disciplinasMatriculadas[i] = disciplina;
                return "Matricula realizada com sucesso na disciplina: " + disciplina;
            }
        }

        return "Erro ao realizar matrícula";
    }

    String cancelarMatricula(String disciplina) {
        for (int i = 0; i < disciplinasMatriculadas.length; i++) {
            if (disciplinasMatriculadas[i] != null && disciplinasMatriculadas[i].equals(disciplina)) {
                disciplinasMatriculadas[i] = null;
                return "Cancelamento da matrícula da disciplina " + disciplina + "executado com sucesso";
            }
        }
        return "Aluno não está matriculado na disciplina " + disciplina + ", portanto não é possível cancelar esta matrícula";
    }

    String imprime() {
        String resultado = "---------------------------------------------\n" +
        "Nome: " + nome + "\n" +
        "Idade: " + idade + "\n" +
        "Matrícula: " + matricula + "\n" +
        "Curso: " + curso + "\n" +
        "Período: " + periodo + "\n" +
        "Endereço: " + (endereco != null ? endereco : "Não informado") + "\n" +
        "Quantidade de Disciplinas Permitidas: " + quantidadeDisciplinasPermitidas + "\n" +
        "Disciplinas Matriculadas: ";

        boolean temDisciplina = false;
    for (int i = 0; i < disciplinasMatriculadas.length; i++) {
        if (disciplinasMatriculadas[i] != null) {
            resultado += "\n - " + disciplinasMatriculadas[i];
            temDisciplina = true;
        }
    }

    if (!temDisciplina) {
        resultado += "\n - Nenhuma";
    }

        return resultado + "\n--------------------------------------------";
    }
}