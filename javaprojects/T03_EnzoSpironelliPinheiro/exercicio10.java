import java.util.Random;

public class exercicio10 {
    public static void main(String[] args) {
        int[][][] matriz = new int[5][10][3];
        Random rand = new Random();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 3; k++) {
                    matriz[i][j][k] = rand.nextInt(100);
                }
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 3; k++) {
                    System.out.printf("%3d ", matriz[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}