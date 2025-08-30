import java.util.Scanner;
    class ExercicioIV
    {
        public static void main (String args[])
        {
            if (args.length != 0)
            {
                System.out.println ("Este programa nao possui argumentos!");
                System.exit (1);
            }
                Scanner s = new Scanner (System.in);
                System.out.print ("Dado A: ");
                int a = s.nextInt();
                System.out.print ("Dado B: ");
                int b = s.nextInt();
            if (a >= b)
                System.out.println ("Resultado: " + a);
            else
                System.out.println ("Resultado: " + b);
        }
    }

    /* Esse programa recebe dois numeros inteiros que são coletados do usuário a partir do Scanner que foi importado de java.util. Após coletar ambos inteiros, o programa exibe o maior deles como
    resultado. */