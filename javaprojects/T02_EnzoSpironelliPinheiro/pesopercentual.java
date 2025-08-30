import java.util.Scanner;

public class pesopercentual
{
    public static void main (String args[])
    {
        float peso = Float.parseFloat(args[0]);
        System.out.println("O peso é: " + args[0]);

        float pesoMeta = Float.parseFloat(args[1]);
        System.out.println("A meta de peso é: " + args[1]);

        float porcentagem = ((peso - pesoMeta) / peso * 100);

        System.out.println("O percentual a ser perdido é: " + porcentagem);

    }

}