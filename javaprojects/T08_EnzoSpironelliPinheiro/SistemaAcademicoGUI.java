package T08_EnzoSpironelliPinheiro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;

import T08_EnzoSpironelliPinheiro.Aluno;
import T08_EnzoSpironelliPinheiro.SistemaAcademico;


public class SistemaAcademicoGUI extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SistemaAcademicoGUI.class.getName());

    private JTextField txtNome;
    private JTextField txtMatricula;
    private JTextField txtCurso;
    private JTextField txtPeriodo;
    private JTextField txtIdade;
    private JTextField txtEndereco;
    private JTextField txtQtdDisciplinasPermitidas;
    private JTextField txtNomeDisciplina;

    private JButton btnCadastrarAluno;
    private JButton btnExcluirAluno;
    private JButton btnListarAlunos;
    private JButton btnMatricular;
    private JButton btnCancelarMatricula;
    private JButton btnImprimirDetalhes;

    private JTextArea textAreaOutput;
    private JLabel lblStatusMessage;

    private JPanel inputPanel;
    private JPanel buttonPanel;
    private JScrollPane scrollPane;


    public SistemaAcademicoGUI() {
        initComponents();
        setupListeners();
        initializeSistemaAcademico();
    }

    private void initializeSistemaAcademico() {
        if (SistemaAcademico.alunos == null) {
            String qtdAlunosStr = JOptionPane.showInputDialog(this, "Informe a quantidade máxima de alunos que poderão ser cadastrados:", "Configuração Inicial", JOptionPane.QUESTION_MESSAGE);
            try {
                int qtdAlunos = Integer.parseInt(qtdAlunosStr);
                if (qtdAlunos <= 0) {
                    throw new NumberFormatException();
                }
                SistemaAcademico.alunos = new Aluno[qtdAlunos];
                displayStatusMessage("Sistema acadêmico inicializado para " + qtdAlunos + " alunos.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Quantidade inválida ou zero/negativa. Usando 10 alunos como padrão.", "Erro de Configuração", JOptionPane.ERROR_MESSAGE);
                SistemaAcademico.alunos = new Aluno[10];
                displayStatusMessage("Sistema acadêmico inicializado com 10 alunos (padrão).");
            }
        }
    }


    @SuppressWarnings("unchecked")
    private void initComponents() {

        inputPanel = new JPanel();
        buttonPanel = new JPanel();
        textAreaOutput = new JTextArea(15, 50);
        scrollPane = new JScrollPane(textAreaOutput);
        lblStatusMessage = new JLabel("Status: Pronto");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema Acadêmico GUI");
        setLayout(new BorderLayout());

        inputPanel.setLayout(new GridLayout(0, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Dados do Aluno"));

        txtNome = new JTextField(20);
        txtMatricula = new JTextField(20);
        txtCurso = new JTextField(20);
        txtPeriodo = new JTextField(5);
        txtIdade = new JTextField(5);
        txtEndereco = new JTextField(30);
        txtQtdDisciplinasPermitidas = new JTextField(5);
        txtNomeDisciplina = new JTextField(20);

        inputPanel.add(new JLabel("Nome:"));
        inputPanel.add(txtNome);
        inputPanel.add(new JLabel("Matrícula:"));
        inputPanel.add(txtMatricula);
        inputPanel.add(new JLabel("Curso:"));
        inputPanel.add(txtCurso);
        inputPanel.add(new JLabel("Período:"));
        inputPanel.add(txtPeriodo);
        inputPanel.add(new JLabel("Idade:"));
        inputPanel.add(txtIdade);
        inputPanel.add(new JLabel("Endereço:"));
        inputPanel.add(txtEndereco);
        inputPanel.add(new JLabel("Qtd. Disciplinas Permitidas:"));
        inputPanel.add(txtQtdDisciplinasPermitidas);
        inputPanel.add(new JLabel("Disciplina:"));
        inputPanel.add(txtNomeDisciplina);

        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Ações"));

        btnCadastrarAluno = new JButton("Cadastrar Aluno");
        btnExcluirAluno = new JButton("Excluir Aluno");
        btnListarAlunos = new JButton("Listar Alunos");
        btnMatricular = new JButton("Matricular em Disciplina");
        btnCancelarMatricula = new JButton("Cancelar Matrícula");
        btnImprimirDetalhes = new JButton("Imprimir Detalhes Alunos");

        buttonPanel.add(btnCadastrarAluno);
        buttonPanel.add(btnExcluirAluno);
        buttonPanel.add(btnListarAlunos);
        buttonPanel.add(btnMatricular);
        buttonPanel.add(btnCancelarMatricula);
        buttonPanel.add(btnImprimirDetalhes);

        textAreaOutput.setEditable(false);
        textAreaOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        scrollPane.setBorder(BorderFactory.createTitledBorder("Saída do Sistema"));

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
        add(lblStatusMessage, BorderLayout.PAGE_END);

        pack();
        setLocationRelativeTo(null);
    }

    private void setupListeners() {
        btnCadastrarAluno.addActionListener(this::cadastrarAlunoGUI);
        btnExcluirAluno.addActionListener(this::excluirAlunoGUI);
        btnListarAlunos.addActionListener(this::listarAlunosGUI);
        btnMatricular.addActionListener(this::matricularAlunoGUI);
        btnCancelarMatricula.addActionListener(this::cancelarMatriculaGUI);
        btnImprimirDetalhes.addActionListener(this::imprimirDetalhesGUI);
    }

    private void displayStatusMessage(String message) {
        lblStatusMessage.setText("Status: " + message);
    }

    private void displayOutput(String output) {
        textAreaOutput.setText(output);
    }

    private void clearInputFields() {
        txtNome.setText("");
        txtMatricula.setText("");
        txtCurso.setText("");
        txtPeriodo.setText("");
        txtIdade.setText("");
        txtEndereco.setText("");
        txtQtdDisciplinasPermitidas.setText("");
        txtNomeDisciplina.setText("");
    }

    private void cadastrarAlunoGUI(ActionEvent evt) {
        try {
            String nome = txtNome.getText();
            String matricula = txtMatricula.getText();
            String curso = txtCurso.getText();
            String endereco = txtEndereco.getText();
            
            if (nome.isEmpty() || matricula.isEmpty() || curso.isEmpty()) {
                displayStatusMessage("Erro: Nome, Matrícula e Curso são obrigatórios.");
                return;
            }

            int periodo = Integer.parseInt(txtPeriodo.getText());
            int idade = Integer.parseInt(txtIdade.getText());
            int qtdDisciplinasPermitidas = Integer.parseInt(txtQtdDisciplinasPermitidas.getText());

            if (SistemaAcademico.totalAlunos >= SistemaAcademico.alunos.length) {
                displayStatusMessage("Erro: Limite de alunos atingido! Max: " + SistemaAcademico.alunos.length);
                return;
            }

            Aluno novoAluno = new Aluno(nome, matricula, curso, periodo, idade, qtdDisciplinasPermitidas);
            novoAluno.setEndereco(endereco);

            SistemaAcademico.alunos[SistemaAcademico.totalAlunos++] = novoAluno;
            displayStatusMessage("Aluno " + nome + " cadastrado com sucesso!");
            displayOutput("Aluno cadastrado:\n" + novoAluno.imprime());
            clearInputFields();

        } catch (NumberFormatException ex) {
            displayStatusMessage("Erro de entrada: Período, Idade ou Qtd. Disciplinas devem ser números válidos.");
            logger.log(Level.SEVERE, "Erro de formato ao cadastrar aluno", ex);
        } catch (Exception ex) {
            displayStatusMessage("Erro inesperado ao cadastrar aluno: " + ex.getMessage());
            logger.log(Level.SEVERE, "Erro ao cadastrar aluno", ex);
        }
    }

    private void excluirAlunoGUI(ActionEvent evt) {
        String nomeAluno = txtNome.getText();
        if (nomeAluno.isEmpty()) {
            displayStatusMessage("Por favor, digite o nome do aluno a ser excluído.");
            return;
        }
        
        boolean encontrado = false;
        String resultadoMensagem = "Aluno " + nomeAluno + " não encontrado.";
        for (int i = 0; i < SistemaAcademico.totalAlunos; i++) {
            if (SistemaAcademico.alunos[i].getNome().equalsIgnoreCase(nomeAluno)) {
                for (int j = i; j < SistemaAcademico.totalAlunos - 1; j++) {
                    SistemaAcademico.alunos[j] = SistemaAcademico.alunos[j + 1];
                }
                SistemaAcademico.alunos[--SistemaAcademico.totalAlunos] = null;
                resultadoMensagem = "Aluno " + nomeAluno + " excluído com sucesso.";
                encontrado = true;
                break;
            }
        }
        displayStatusMessage(resultadoMensagem);
        listarAlunosGUI(null);
        clearInputFields();
    }

    private void listarAlunosGUI(ActionEvent evt) {
        if (SistemaAcademico.totalAlunos == 0) {
            displayOutput("Nenhum aluno cadastrado.");
            displayStatusMessage("Lista de alunos vazia.");
            return;
        }
        StringBuilder sb = new StringBuilder("Alunos Cadastrados:\n");
        for (int i = 0; i < SistemaAcademico.totalAlunos; i++) {
            sb.append("- ").append(SistemaAcademico.alunos[i].getNome()).append("\n");
        }
        displayOutput(sb.toString());
        displayStatusMessage("Lista de alunos exibida.");
    }

    private void matricularAlunoGUI(ActionEvent evt) {
        String nomeAluno = txtNome.getText();
        String nomeDisciplina = txtNomeDisciplina.getText();

        if (nomeAluno.isEmpty() || nomeDisciplina.isEmpty()) {
            displayStatusMessage("Preencha Nome do Aluno e Nome da Disciplina para matricular.");
            return;
        }

        Aluno aluno = SistemaAcademico.buscarAlunoPorNome(nomeAluno);
        if (aluno != null) {
            if (aluno.getQuantidadeDisciplinasPermitidas() == 0) {
                String qtdDisciplinasStr = JOptionPane.showInputDialog(this, "Aluno " + aluno.getNome() + " não tem limite de disciplinas definido.\nQuantas disciplinas ele poderá cursar?");
                try {
                    int qtd = Integer.parseInt(qtdDisciplinasStr);
                    int alunoIndex = -1;
                    for (int i = 0; i < SistemaAcademico.totalAlunos; i++) {
                        if (SistemaAcademico.alunos[i].equals(aluno)) {
                            alunoIndex = i;
                            break;
                        }
                    }
                    if (alunoIndex != -1) {
                         SistemaAcademico.alunos[alunoIndex] = new Aluno(aluno.getNome(), aluno.getMatricula(), aluno.getCurso(), aluno.getPeriodo(), aluno.getIdade(), qtd);
                         aluno = SistemaAcademico.alunos[alunoIndex];
                    } else {
                        displayStatusMessage("Erro interno: Aluno não encontrado após busca.");
                        return;
                    }
                    
                } catch (NumberFormatException ex) {
                    displayStatusMessage("Erro: Quantidade de disciplinas inválida ou não informada.");
                    logger.log(Level.WARNING, "Qtd de disciplinas inválida para matrícula", ex);
                    return;
                }
            }

            String resultadoMatricula = SistemaAcademico.matricularAlunoEmDisciplina(aluno, nomeDisciplina);
            displayStatusMessage(resultadoMatricula);
            displayOutput("Estado atual do aluno " + aluno.getNome() + ":\n" + aluno.imprime());
        } else {
            displayStatusMessage("Aluno '" + nomeAluno + "' não encontrado para matrícula.");
        }
        clearInputFields();
    }

    private void cancelarMatriculaGUI(ActionEvent evt) {
        String nomeAluno = txtNome.getText();
        String nomeDisciplina = txtNomeDisciplina.getText();

        if (nomeAluno.isEmpty() || nomeDisciplina.isEmpty()) {
            displayStatusMessage("Preencha Nome do Aluno e Nome da Disciplina para cancelar.");
            return;
        }

        Aluno aluno = SistemaAcademico.buscarAlunoPorNome(nomeAluno);
        if (aluno != null) {
            String resultadoCancelamento = SistemaAcademico.cancelarMatricula(aluno, nomeDisciplina);
            displayStatusMessage(resultadoCancelamento);
            displayOutput("Estado atual do aluno " + aluno.getNome() + ":\n" + aluno.imprime());
        } else {
            displayStatusMessage("Aluno '" + nomeAluno + "' não encontrado para cancelar matrícula.");
        }
        clearInputFields();
    }

    private void imprimirDetalhesGUI(ActionEvent evt) {
        displayOutput(SistemaAcademico.imprimirListaDeAlunosEDisciplinas());
        displayStatusMessage("Detalhes de todos os alunos exibidos.");
        clearInputFields();
    }


    public static void main(String args[]) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
            logger.log(Level.SEVERE, null, ex);
        }

        EventQueue.invokeLater(() -> new SistemaAcademicoGUI().setVisible(true));
    }
}