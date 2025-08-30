import java.util.Scanner;

public class UsaQuadrado {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int lado;

        System.out.println("Digite o tamanho do lado do quadrado: ");
        lado = s.nextInt();

        Quadrado quadrado = new Quadrado(lado);

        System.out.println("O perímetro do quadrado é " + quadrado.perimetroQuadrado());
        System.out.println("A área do quadrado é " + quadrado.areaQuadrado());

        s.close();

    }
}