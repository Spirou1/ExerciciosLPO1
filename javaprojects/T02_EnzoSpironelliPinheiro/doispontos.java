import java.util.Scanner;

public class doispontos
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira o primeiro ponto no eixo X: ");
        float X1 = s.nextFloat();
        System.out.println("Insira o primeiro ponto no eixo Y: ");
        float Y1 = s.nextFloat();

        System.out.println("Insira o segundo ponto no eixo X: ");
        float X2 = s.nextFloat();
        System.out.println("Insira o segundo ponto no eixo Y: ");
        float Y2 = s.nextFloat();

       double distancia = Math.sqrt(Math.pow(X2 - X1, 2) + Math.pow(Y2 - Y1, 2));
       System.out.printf("A distância entre os pontos é: %.2f%n", distancia);

    }
}