import java.util.Scanner;

public class exercicio14 {

    public static void main(String[] args) {
        String[] matrizStrings = new String[10];
        leituraMatriz(matrizStrings);

        Scanner s = new Scanner(System.in);
        System.out.print("Digite a string que deseja buscar: ");
        String busca = s.nextLine();

        int posicao = buscarString(matrizStrings, busca);
        if (posicao >= 0) {
            System.out.println("String encontrada na posição: " + posicao);
        } else {
            System.out.println("String não encontrada.");
        }

        s.close();
    }

    
    public static void leituraMatriz(String[] matrizStrings) {
        Scanner s = new Scanner(System.in);
        for (int i = 0; i < matrizStrings.length; i++) {
            System.out.printf("Digite a %da string: ", i + 1);
            matrizStrings[i] = s.nextLine();
        }
        s.close();
    }

    public static int buscarString(String[] matrizStrings, String busca) {
        for (int i = 0; i < matrizStrings.length; i++) {
            if (matrizStrings[i].equals(busca)) {
                return i;
            }
        }
        return -1;
    }
}
