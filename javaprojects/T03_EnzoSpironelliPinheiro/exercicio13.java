import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int numAmostras = 0;

        System.out.println("Insira o numero de amostras que deseja usar: ");
        numAmostras = s.nextInt();

        int[] amostras = new int[numAmostras];

        for (int i = 0; i < amostras.length; i++) {
            System.out.printf("Digite a %da amostra: ", i + 1);
            amostras[i] = s.nextInt();
        }

        double desvioPadrao = calculoDesvioPadrao(amostras);
        System.out.println("O desvio padrao da amostra utilizada é: " + desvioPadrao);

        s.close();
    }

    public static double calculoDesvioPadrao (int[] amostras) {
        int n = amostras.length;
        double soma = 0;

        for (int i = 0; i < n; i++) {
            soma += amostras[i];
        }

        double media = soma / n;
        double somaQuadrados = 0;

        for (int i = 0; i < n; i++) {
            somaQuadrados += Math.pow(amostras[i] - media, 2);
        }

        return Math.sqrt(somaQuadrados / (n-1));

    }
}