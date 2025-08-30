import java.util.ArrayList;
import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        int total = 0;

        System.out.println("Digite numeros inteiros, o resultado sera a media deles: (DIGITE FIM PARA ENCERRAR) ");

        while (true) {
            System.out.println("Numero: ");
            String entrada = s.nextLine();

             if (entrada.equalsIgnoreCase("fim")) {
                break;
            }

            try {
                int numero = Integer.parseInt(entrada);
                numeros.add(numero);
                total += numero;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro ou 'fim'.");
            }
        }

        double media = (double) total / numeros.size();
        System.out.printf("Media dos numeros: %.2f\n", media);

        s.close();
    }
}