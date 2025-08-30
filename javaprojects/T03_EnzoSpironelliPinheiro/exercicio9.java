import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Digite uma frase, o programa dirá se ela é palíndroma ou não: ");
        String frase = s.nextLine();
        String limpa = frase.replaceAll("\\s+", "").toLowerCase();
        String inversa = "";

        for (int i = limpa.length() - 1; i >= 0; i--) {
            inversa += limpa.charAt(i);
        }

        if (limpa.equals(inversa)) {
            System.out.println("A frase é palíndromo!");
        } else {
            System.out.println("A frase NÃO é palíndromo!");
        }

        s.close();
    }
}
