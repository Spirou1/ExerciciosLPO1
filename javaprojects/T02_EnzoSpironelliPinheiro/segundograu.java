import java.util.Scanner;

public class segundograu
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira o coeficiente A da equação de segundo grau: ");
        double A = s.nextDouble();
        System.out.println("Insira o coeficiente B: ");
        double B = s.nextDouble();
        System.out.println("Insira o coeficiente C: ");
        double C = s.nextDouble();

        double delta = (B * B - 4 * A * C);
        double X1 = ((-B + Math.sqrt(delta)) / (2 * A));
        double X2 = ((-B - Math.sqrt(delta)) / (2 * A));

        System.out.printf("As raízes da equação são: x1 = %.2f e x2 = %.2f%n", X1, X2);
    }
}