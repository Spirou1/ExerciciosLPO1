import java.util.Scanner;

public class SomaMediaNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;
        int contador = 0;
        String entrada;

        System.out.println("Informe os números na sequencia solicitada.");
        System.out.println("Para sair digite 'S'");

        while (true) {
            contador++;
            System.out.print("Numero " + contador + "=");
            entrada = scanner.next();

            if (entrada.equalsIgnoreCase("S")) {
                contador--; 
                break;
            }

            try {
                double numero = Double.parseDouble(entrada);
                soma += numero;
            } catch (NumberFormatException e) {
                System.out.println("Erro de entrada.");
                System.out.println(entrada + " não é um numérico válido. Tente novamente ou digite S para sair.");
                contador--;
            }
        }

        if (contador > 0) {
            double media = soma / contador;
            System.out.println("A soma dos número digitados é=" + soma);
            System.out.println("A média dos números digitados é=" + media);
        } else {
            System.out.println("Nenhum número válido foi digitado.");
        }

        scanner.close();
    }
}