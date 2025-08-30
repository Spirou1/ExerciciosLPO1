import java.util.Scanner;

public class UsaCircunferencia {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double raio;

        System.out.println("Digite o raio da circunferencia: ");
        raio = s.nextDouble();

        Circunferencia circunferencia = new Circunferencia(raio);

        System.out.println("A área da circunferencia é: " + circunferencia.calculaArea(raio));

        s.close();
    }
}