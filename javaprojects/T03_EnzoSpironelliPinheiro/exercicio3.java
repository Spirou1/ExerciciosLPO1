import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {

        int[] numeros = new int[20];
        int contador = 0;
        int total = 0;

        Scanner s = new Scanner(System.in);
        System.out.println("Insira 20 numeros. O resultado sera a media dos pares: ");

        while (contador < 20) {

            String entrada = s.nextLine();

            try {
                int numero = Integer.parseInt(entrada);

                numeros[contador] = numero;
                if (numero % 2 == 0) {
                    total += numero;
                }
                contador++;

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite novamente");
            }
        }

        s.close();

        System.out.println("A soma dos números pares é: " + total);

    }
}