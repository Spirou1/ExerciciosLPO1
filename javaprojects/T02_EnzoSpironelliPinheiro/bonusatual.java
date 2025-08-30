import java.util.Scanner;

public class bonusatual {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        
        System.out.println("Insira o cargo do funcionário (Diretor, Gerente, Analista, Programador, Auxiliar de Limpeza): ");
        String cargo = s.nextLine();
        System.out.println("Insira o salário atual do funcionário: ");
        float salario = s.nextFloat();
        float bonus = 0;
        
        switch (cargo.toLowerCase()) {
            case "diretor":
                System.out.println("Quantos departamentos o Diretor gerencia? ");
                int departamentos = s.nextInt();
                bonus = (4 * salario) + (departamentos * 3000);
                break;
            case "gerente":
                System.out.println("Quantas pessoas o Gerente gerencia? ");
                int pessoas = s.nextInt();
                bonus = (2 * salario) + (pessoas * 100);
                break;
            case "analista":
                bonus = salario; 
                break;
            case "programador":
                bonus = 0.8f * salario; 
                break;
            case "auxiliar de limpeza":
                bonus = 0.5f * salario; 
                break;
            default:
                System.out.println("Cargo inválido.");
                return;
        }

        System.out.printf("O bônus anual do funcionário é: R$ %.2f%n", bonus);
        
    }
}
