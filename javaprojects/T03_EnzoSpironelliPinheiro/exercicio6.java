
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double[] indices = new double[7];
        double total = 0;
        

        
        System.out.println("Digite 7 indíces pluviométricos (1 para cada dia): ");
    
        for (int i = 0; i < 7; i++) {
            indices[i] = s.nextDouble();
            total += indices[i];
        }

        int maiorDia = 0, menorDia = 0;
        double maior = indices[0], menor = indices[0];

        for (int j = 0; j < 7; j++) {
            if (indices[j] > maior) {
                maior = indices[j];
                maiorDia = j;
            }
            
            if (indices [j] < menor) {
                menor = indices[j];
                menorDia = j;
            }
        }
        System.out.println("Media dos indices: " + total / 7.0);
        System.out.println("Maior indice: " + maior + " no dia: " + (maiorDia + 1));
        System.out.println("Menor indice: " + menor + " no dia: " + (menorDia + 1));

        s.close();
    }
}