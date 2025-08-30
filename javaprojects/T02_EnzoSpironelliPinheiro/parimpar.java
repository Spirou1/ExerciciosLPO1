import java.util.Scanner;

class parimpar
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira um número e será mostrado se ele é par ou ímpar: ");
        int num = s.nextInt();
            if ((num % 2 == 0 ))
            {
                System.out.println("O número '" + num + "'par!");
            }
            else
            {
                System.out.println("O número '" + num + "'é ímpar!");
            }
    }
}