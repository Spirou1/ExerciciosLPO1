import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int numFuncionarios = 0;
        double totalSalario = 0.0;


        System.out.println("Insira quantos funcionários existem na empresa: ");
        numFuncionarios = s.nextInt();
        s.nextLine();

        double[] salarios = new double[numFuncionarios];
        String[] nomes = new String[numFuncionarios];

        for (int i = 0; i < numFuncionarios; i++) {

            String nome = "";
            double salario = -1;
            
            while (nome.length() < 3) {
            System.out.printf("Nome: ");
            nome = s.nextLine();
            if (nome.length() < 3) {
                System.out.println("Nome deve ter pelo menos 3 caracteres");
            }
            }
            nomes[i] = nome;

            while (salario < 0) {
            System.out.printf("Salario do funcionario: ");
            salario = s.nextDouble();
            s.nextLine();
            if (salario < 0) {
                System.out.println("Salario nao deve ser menor que 0");
            }
            }
            salarios[i] = salario;
        }

        for (int j = 0; j < numFuncionarios; j++) {
            totalSalario += salarios[j];
        }

        double mediaSalarial = totalSalario / numFuncionarios;

        System.out.println("Media salarial: " + mediaSalarial);
        System.out.println("----------------------------");
        System.out.println("Funcionarios que ganham acima da media: ");
        for (int x = 0; x < numFuncionarios; x++) {
            if (salarios[x] > mediaSalarial) {
                System.out.println("Nome: " + nomes[x]);
                System.out.println("Salario: " + salarios[x]);
                System.out.println("----------------------------");
            }
        }

        s.close();
    }
}