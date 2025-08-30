import java.util.Scanner;

public class exercicio12 {
    static int dimensao;
    static double[][] matriz;

    public static void main(String[] args) {
        
        criarMatriz();
        somaDiagonais();
    }

    public static void criarMatriz() {
        Scanner s = new Scanner(System.in);

        System.out.println("Informe a dimensão da matriz: ");
        dimensao = s.nextInt();

        matriz = new double[dimensao][dimensao];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("Informe %do valor da %da linha : ", j + 1, i + 1);
                matriz[i][j] = s.nextDouble();
            }
        } 
        s.close();
    }

    public static void somaDiagonais() {
        double somaDiagPrincipal = 0;
        double somaDiagSecundaria = 0;

        for (int i = 0; i < dimensao; i++) {
            somaDiagPrincipal += matriz[i][i];
            somaDiagSecundaria += matriz[i][dimensao - 1 - i];
        }

        System.out.println("Soma da diagonal principal: " + somaDiagPrincipal);
        System.out.println("Soma da diagonal secundária: " + somaDiagSecundaria);   
    }

}

