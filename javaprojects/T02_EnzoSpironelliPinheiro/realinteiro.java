import java.util.Scanner;

public class realinteiro
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira um valor inteiro: ");
        int inteiro = s.nextInt();
        System.out.println("Insira um valor real: ");
        float real = s.nextFloat();


        System.out.printf("O resultado da soma dos dois valores é: %.3f%n", + (inteiro + real));
    }
}