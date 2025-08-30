import java.util.Scanner;

public class SistemaAcademico {
    static Aluno[] alunos;
    static Professor[] professores;
    static Disciplina[] disciplinas;
    static int totalProfessores = 0;
    static int totalAlunos = 0;
    static int totalDisciplinas = 0;
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Informe a quantidade de alunos que serão cadastrados: ");
        int qtdAlunos = s.nextInt();
        s.nextLine(); // limpar buffer
        alunos = new Aluno[qtdAlunos];
        System.out.print("Informe a quantidade de disciplinas totais: ");
        int qtdDisciplinas = s.nextInt();
        s.nextLine();
        disciplinas = new Disciplina[qtdDisciplinas];
        System.out.print("Informe a quantidade de professores que serão cadastrados: ");
        int qtdProfessores = s.nextInt();
        s.nextLine();
        professores = new Professor[qtdProfessores];
        

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar professor");
            System.out.println("3 - Cadastrar disciplina");
            System.out.println("4 - Inserir professor na disciplina");
            System.out.println("5 - Matricular aluno na disciplina");
            System.out.println("6 - Imprimir lista de alunos, professores e disciplinas");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            int op = s.nextInt();
            s.nextLine(); // limpar buffer

            switch (op) {
                case 1: 
                cadastraAluno();
                break;

                case 2:
                cadastraProfessor();
                break;

                case 3:
                cadastraDisciplina();
                break;

                case 4:
                insereProfessorDisciplina();
                break;

                case 5:
                matriculaAlunoDisciplina();
                break;

                case 6:
                imprimeAlunos();
                imprimeDisciplinas();
                imprimeProfessores();
                break;

                case 7:
                s.close();
                return;

                default: 
                System.out.println("Opção inválida. Por favor, escolha uma opção entre 1 e 7.");
                break;
            }   
        }
    }

    public static void cadastraAluno() {
        String nome, endereco, curso, matricula;
        int idade, periodo;
        System.out.println("Insira o nome do aluno");
        nome = s.nextLine();
        System.out.println("Insira a idade");
        idade = s.nextInt();
        s.nextLine();
        System.out.println("Insira o endereco: ");
        endereco = s.nextLine();
        System.out.println("Insira o curso: ");
        curso = s.nextLine();
        System.out.println("Insira o periodo: ");
        periodo = s.nextInt();
        s.nextLine();
        System.out.println("Insira o numero da matricula: ");
        matricula = s.nextLine();
        
        Aluno novoAluno = new Aluno(nome, endereco, idade, curso, matricula, periodo);
        alunos[totalAlunos] = novoAluno;
        totalAlunos++;
        System.out.println("Aluno cadastrado com sucesso");
    }

    public static void cadastraProfessor() {
        String nome, endereco, curso;
        int idade;
        double salario;
        System.out.println("Insira o nome do professor: ");
        nome = s.nextLine();
        System.out.println("Insira a idade: ");
        idade = s.nextInt();
        s.nextLine();
        System.out.println("Insira o endereco: ");
        endereco = s.nextLine();
        System.out.println("Insira o curso: ");
        curso = s.nextLine();
        System.out.println("Insira o salario: ");
        salario = s.nextDouble();
        s.nextLine();

        Professor novoProfessor = new Professor(nome, endereco, idade, salario, curso);
        professores[totalProfessores] = novoProfessor;
        totalProfessores++;
        System.out.println("Professor cadastrado com sucesso");
    }

    public static void cadastraDisciplina() {
        String codigo, nome;
        System.out.println("Insira o codigo da disciplina: ");
        codigo = s.nextLine();
        System.out.println("Insira o nome da disciplina: ");
        nome = s.nextLine();

        Disciplina novaDisciplina = new Disciplina(codigo, nome);
        disciplinas[totalDisciplinas] = novaDisciplina;
        totalDisciplinas++;
        System.out.println("Disciplina cadastrada com sucesso");
    }

    public static void insereProfessorDisciplina() {
        int op1 = 0;
        int op2 = 0;

        if (totalProfessores == 0) {
            System.out.println("Nenhum professor cadastrado. Cadastre um professor primeiro.");
            return;
        }
        if (totalDisciplinas == 0) {
            System.out.println("Nenhuma disciplina cadastrada. Cadastre uma disciplina primeiro.");
            return;
        }
    
        imprimeProfessores();
        System.out.print("Selecione o NÚMERO do professor que deseja atribuir uma disciplina: ");
        op1 = s.nextInt();
        s.nextLine();
    
        if (op1 < 0 || op1 >= totalProfessores) {
            System.out.println("Numero do professor invalido!");
            return;
        }

        imprimeDisciplinas();
        System.out.println("Selecione o número da disciplina em que deseja inserir esse professor: ");
        op2 = s.nextInt();
        s.nextLine();

        if (op2 < 0 || op2 >= totalDisciplinas) {
            System.out.println("Numero da disciplina invalido!");
            return;
        }
    
        professores[op1].adicionarDisciplinaMinistrada(disciplinas[op2]);
    }

    public static void matriculaAlunoDisciplina() {
        int op1 = 0;
        int op2 = 0;
        imprimeAlunos();
        System.out.println("Selecione o aluno que deseja matricular: ");
        op1 = s.nextInt();
        s.nextLine();
        System.out.println("Selecione a disciplina na qual você deseja matricular esse aluno");
        imprimeDisciplinas();
        op2 = s.nextInt();
        s.nextLine();

        alunos[op1].matricularDisciplina(disciplinas[op2]);
    }

    public static void imprimeProfessores() {
        for (int i = 0; i < totalProfessores; i++) {
            System.out.println(i + " " + professores[i].getNome() + " " + professores[i].getCurso());
        }
    }

    public static void imprimeDisciplinas() {
        for (int i = 0; i < totalDisciplinas; i++) {
            System.out.println(i + " " + disciplinas[i].getNome() + " " + disciplinas[i].getCodigo());
        }
    }

    public static void imprimeAlunos() {
        for (int i = 0; i < totalAlunos; i++) {
            System.out.println(i + " " + alunos[i].getNome() + " " + alunos[i].getCurso());
        }
    }


    
}
