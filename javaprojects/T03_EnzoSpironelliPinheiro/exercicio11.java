import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double[][] matriz = new double[3][3];
        double determinante = 0;
        double diagPrin1, diagPrin2, diagPrin3, diagSec1, diagSec2, diagSec3 = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("Informe %do valor da %da linha : ", j + 1, i + 1);
                matriz[i][j] = s.nextDouble();
            }
        }

      diagPrin1 = matriz[0][0] * matriz[1][1] * matriz[2][2];
      diagPrin2 = matriz[0][1] * matriz[1][2] * matriz[2][0];
      diagPrin3 = matriz[0][2] * matriz[1][0] * matriz[2][1];
      // Diagonais Secundárias
      diagSec1 = matriz[2][0] * matriz[1][1] * matriz[0][2];
      diagSec2 = matriz[2][1] * matriz[1][2] * matriz[0][0];
      diagSec3 = matriz[2][2] * matriz[1][0] * matriz[0][1];

      determinante = -(diagSec1 + diagSec2 + diagSec3) + (diagPrin1 + diagPrin2 + diagPrin3);
      System.out.println("O determinante da matriz eh : " + determinante);
      s.close();

    }
}