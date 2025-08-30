package Ex12;
import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Cadastro de Funcionário ---");
        System.out.print("Nome do Funcionário: ");
        String nomeFuncionario = scanner.nextLine();
        System.out.print("Endereço do Funcionário: ");
        String enderecoFuncionario = scanner.nextLine();
        System.out.print("Idade do Funcionário: ");
        int idadeFuncionario = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("Número de Matrícula: ");
        String matriculaFuncionario = scanner.nextLine();
        System.out.print("Ramal: ");
        int ramalFuncionario = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("Cargo: ");
        String cargoFuncionario = scanner.nextLine();
        System.out.print("Salário: ");
        double salarioFuncionario = scanner.nextDouble();
        scanner.nextLine(); 

        Funcionario funcionario = new Funcionario(nomeFuncionario, enderecoFuncionario, idadeFuncionario,
                                                matriculaFuncionario, ramalFuncionario, cargoFuncionario, salarioFuncionario);

        System.out.println("\n--- Cadastro de Voluntário ---");
        System.out.print("Nome do Voluntário: ");
        String nomeVoluntario = scanner.nextLine();
        System.out.print("Endereço do Voluntário: ");
        String enderecoVoluntario = scanner.nextLine();
        System.out.print("Idade do Voluntário: ");
        int idadeVoluntario = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Horário de atuação: ");
        String horarioVoluntario = scanner.nextLine();
        System.out.print("Atividade Principal: ");
        String atividadeVoluntario = scanner.nextLine();

        Voluntario voluntario = new Voluntario(nomeVoluntario, enderecoVoluntario, idadeVoluntario,
                                              horarioVoluntario, atividadeVoluntario);

        System.out.println("\n--- Dados Cadastrados ---");

        System.out.println("\nDados do Funcionário:");
        System.out.println(funcionario.toString()); 
        System.out.println("Idade do Funcionário: " + funcionario.getIdade());

        System.out.println("\nDados do Voluntário:");
        System.out.println(voluntario.toString()); 
        System.out.println("Idade do Voluntário: " + voluntario.getIdade());

        scanner.close(); 
    }
}