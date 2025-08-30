import java.util.Scanner;

public class exercicio5 {
    
    static String[] extenso = {
        "zero", "um", "dois", "três", "quatro", "cinco", "seis", "sete", "oito", "nove",
        "dez", "onze", "doze", "treze", "quatorze", "quinze", "dezesseis", "dezessete", "dezoito", "dezenove",
        "vinte", "vinte e um", "vinte e dois", "vinte e três", "vinte e quatro", "vinte e cinco",
        "vinte e seis", "vinte e sete", "vinte e oito", "vinte e nove",
        "trinta", "trinta e um", "trinta e dois", "trinta e três", "trinta e quatro", "trinta e cinco",
        "trinta e seis", "trinta e sete", "trinta e oito", "trinta e nove",
        "quarenta", "quarenta e um", "quarenta e dois", "quarenta e três", "quarenta e quatro", "quarenta e cinco",
        "quarenta e seis", "quarenta e sete", "quarenta e oito", "quarenta e nove"
    };
    
    
    public static void numeroExtenso(int numero) {
        if (numero >= 0 && numero <= 49) {
            System.out.println("Número por extenso: " + extenso[numero]);
        } else {
            System.out.println("Número fora do intervalo!");
        }
    }
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int numero = -1;

        while (numero < 0 || numero > 49) {
            System.out.println("Digite um inteiro entre 0 e 49: ");
            numero = s.nextInt();
        }

        numeroExtenso(numero);
        s.close();
        
    }
}