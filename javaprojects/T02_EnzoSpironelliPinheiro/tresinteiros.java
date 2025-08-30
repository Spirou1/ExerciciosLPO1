import java.util.Scanner;

public class tresinteiros
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira o primeiro inteiro: ");
        int R = s.nextInt();
        System.out.println("Insira o segundo inteiro: ");
        int S = s.nextInt();
        System.out.println("Insira o terceiro inteiro: ");
        int T = s.nextInt();

        while (R == S || S == T || R == T) {
            System.out.println("Nao sao permitidos numeros iguais.");
            System.out.println("Insira o primeiro inteiro (R): ");
            R = s.nextInt();
            System.out.println("Insira o segundo inteiro (S): ");
            S = s.nextInt();
            System.out.println("Insira o terceiro inteiro (T): ");
            T = s.nextInt();
        }

        if (R > S && R > T)
        {
            System.out.println("O maior número é R: " + R);
        }
        else if (S > R && S > T)
        {
            System.out.println("O maior número é S: " + S);
        }
        else if (T > R && T > S)
        {
            System.out.println("O maior número é T: " + T);
        }



    }
}