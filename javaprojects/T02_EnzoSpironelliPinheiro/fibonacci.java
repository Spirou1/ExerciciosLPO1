import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Insira um número inteiro positivo: ");
        int limite = s.nextInt();

        int a = 0, b = 1;

        System.out.print("Série de Fibonacci até " + limite + ": ");
        while (a <= limite) {
            System.out.print(a + " ");
            int temp = a;
            a = b;
            b = temp + b;
        }

        s.close();
    }
}
