import java.util.Scanner;

public class velocidade
{
    public static void main(String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira a distância percorrida (Km): ");
        float d = s.nextFloat();
        System.out.println("Insira o tempo gasto (horas): ");
        float tempo = s.nextFloat();

        float media = (d / tempo);
        System.out.printf("A velocidade média foi de: %.2f km/h%n", media);
    }
}