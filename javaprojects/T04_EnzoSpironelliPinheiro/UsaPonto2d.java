import java.util.Scanner;

public class UsaPonto2d {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor de x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Digite o valor de y1: ");
        double y1 = scanner.nextDouble();

        System.out.print("Digite o valor de x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Digite o valor de y2: ");
        double y2 = scanner.nextDouble();

        Ponto2d ponto1 = new Ponto2d(x1, y1);
        Ponto2d ponto2 = new Ponto2d(x2, y2);

        double distancia = ponto1.calculaDistancia(ponto2);
        System.out.printf("A distância entre os pontos é: %.2f\n", distancia);

        scanner.close();
    }
}
