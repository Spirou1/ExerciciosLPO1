/**
 * Classe que calcula o faturamento anual e o faturamento mensal com multas
 * de uma locadora de DVDs, com base na quantidade de DVDs em estoque,
 * preço do aluguel e atrasos na devolução.
 * 
 * @author Enzo Spironelli Pinheiro
 */


import java.util.Scanner;

public class locadora 
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        System.out.println("Insira a quantidade de DVDs em estoque na locadora: ");
        int qtd = s.nextInt();
        System.out.println("Insira o preço de aluguel de cada DVD: ");
        float preco = s.nextFloat();
        System.out.println("Insira a quantidade de atrasos: ");
        int atraso = s.nextInt();
        

        float faturamento = (((qtd / 3.0f) * preco) * 12);
        float faturamentoMultas = (atraso * ((preco/100) * 10)) * 30;
        System.out.printf("O faturamento anual é: R$ %.2f%n", faturamento);
        System.out.printf("O faturamento mensal com multas é: R$ %.2f%n", faturamentoMultas);
    }
}