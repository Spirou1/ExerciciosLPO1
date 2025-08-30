import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        
        double[] numeros = new double[100];
        int contador = 0;
        int total = 0;
        
        Scanner s = new Scanner(System.in);
        System.out.println("Insira valores e o resultado será a média deles:\n(PRESSIONE S PARA SAIR)");

        while (contador < 50) {

            String entrada = s.nextLine();

            if (entrada.equalsIgnoreCase("s")) {
                break;
            }

            try {
                double numero = Double.parseDouble(entrada);
                numeros[contador] = numero;
                total += numero;
                contador++;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite novamente");
            }

        }

        s.close();

        System.out.println("A média é: " + total / contador);
    }
}
