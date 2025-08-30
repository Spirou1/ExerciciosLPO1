import java.util.Scanner;


public class Programa {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Digite o nome da pessoa: ");
        String nome = s.nextLine();

        System.out.print("Digite a idade da pessoa: ");
        int idade = s.nextInt();
        s.nextLine(); 

        System.out.print("Digite o endereço da pessoa: ");
        String endereco = s.nextLine();

        Pessoa pessoa = new Pessoa(nome, idade, endereco);

        System.out.println("\n--- Dados da Pessoa ---");
        pessoa.fazAniversario();
        pessoa.imprime();
        s.close();
    }
}