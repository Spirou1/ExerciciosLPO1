import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double deposito = 0.0;
        double montante = 0.0;
        double saldo = 0.0;
        int mes = 0;

        System.out.println("Digite o valor do depósito: ");
        deposito = s.nextDouble();

        System.out.println("Digite o valor do montante: ");
        montante = s.nextDouble();

        while (saldo < montante) {
            saldo += deposito;
            saldo *= 1.005;
            mes++;
            System.out.printf("Mes %d: R$ %.2f\n", mes, saldo);
        }

        System.out.printf("\nTotal de meses: %d\nValor final acumulado: R$ %.2f\n", mes, saldo);
        s.close();
    }
}