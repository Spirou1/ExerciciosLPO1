import java.util.Scanner;

public class SistemaAcademico {
    static Aluno[] alunos;
    static int totalAlunos = 0;
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Informe a quantidade de alunos que serão cadastrados: ");
        int qtdAlunos = s.nextInt();
        s.nextLine(); // limpar buffer
        alunos = new Aluno[qtdAlunos];

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Excluir aluno por nome");
            System.out.println("3 - Listar Alunos");
            System.out.println("4 - Matricular Aluno em Disciplina");
            System.out.println("5 - Cancelar Matrícula");
            System.out.println("6 - Imprimir lista Alunos e Disciplinas Matriculadas");
            System.out.println("7 -Sair");
            System.out.print("Escolha uma opção: ");
            int op = s.nextInt();
            s.nextLine(); // limpar buffer

            switch (op) {
                case 1: cadastrarAluno(); break;
                case 2:
                    System.out.print("Nome do aluno a ser excluído: ");
                    excluirAlunoPorNome(s.nextLine());
                    break;
                case 3: listarAlunos(); break;
                case 4:
                    System.out.print("Nome do aluno: ");
                    Aluno a = buscarAlunoPorNome(s.nextLine());
                    if (a != null && a.getDisciplinasMatriculadas().length == 0) {
                        System.out.print("Quantas disciplinas ele poderá cursar? ");
                        int qtd = s.nextInt(); s.nextLine();
                        a = new Aluno(a.getNome(), "temp", "temp", 0, 0, qtd); // recriar com tamanho certo
                    }
                    if (a != null) {
                        System.out.print("Nome da disciplina: ");
                        System.out.println(matricularAlunoEmDisciplina(a, s.nextLine()));
                    }
                    break;
                case 5:
                    System.out.print("Nome do aluno: ");
                    Aluno a2 = buscarAlunoPorNome(s.nextLine());
                    if (a2 != null) {
                        System.out.print("Disciplina: ");
                        System.out.println(cancelarMatricula(a2, s.nextLine()));
                    }
                    break;
                case 6: System.out.println(imprimirListaDeAlunosEDisciplinas()); break;
                case 7: System.out.println("Encerrando..."); return;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    public static void cadastrarAluno() {
        if (totalAlunos >= alunos.length) {
            System.out.println("Limite de alunos atingido!");
            return;
        }

        System.out.print("Nome: ");
        String nome = s.nextLine();
        System.out.print("Matrícula: ");
        String matricula = s.nextLine();
        System.out.print("Curso: ");
        String curso = s.nextLine();
        System.out.print("Período: ");
        int periodo = s.nextInt();
        System.out.print("Idade: ");
        int idade = s.nextInt(); s.nextLine();
        System.out.print("Endereço: ");
        String endereco = s.nextLine();

        // Inicialmente com 0 disciplinas permitidas. Usuário define ao matricular
        Aluno aluno = new Aluno(nome, matricula, curso, periodo, idade, 0);
        alunos[totalAlunos++] = aluno;
        System.out.println("Aluno cadastrado!");
    }

    public static void excluirAlunoPorNome(String nomeAluno) {
        for (int i = 0; i < totalAlunos; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nomeAluno)) {
                for (int j = i; j < totalAlunos - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[--totalAlunos] = null;
                System.out.println("Aluno excluído.");
                return;
            }
        }
        System.out.println("Aluno não encontrado.");
    }

    public static void listarAlunos() {
        if (totalAlunos == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (int i = 0; i < totalAlunos; i++) {
            System.out.println("- " + alunos[i].getNome());
        }
    }

    public static Aluno buscarAlunoPorNome(String nome) {
        for (int i = 0; i < totalAlunos; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                return alunos[i];
            }
        }
        System.out.println("Aluno não encontrado.");
        return null;
    }

    public static String matricularAlunoEmDisciplina(Aluno aluno, String disciplina) {
        return aluno.fazMatricula(disciplina);
    }

    public static String cancelarMatricula(Aluno aluno, String disciplina) {
        return aluno.cancelarMatricula(disciplina);
    }

    public static String imprimirListaDeAlunosEDisciplinas() {
        if (totalAlunos == 0) return "Nenhum aluno cadastrado.";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalAlunos; i++) {
            sb.append(alunos[i].imprime()).append("\n");
        }
        return sb.toString();
    }
}
