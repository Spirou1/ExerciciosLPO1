public class UsaPonto3d {
    public static void main(String[] args) {
    Ponto3d pontoA = new Ponto3d(1, 2, 3, 255, 100);
    Ponto3d pontoB = new Ponto3d(4, 6, 3, 128, 80);

    double distancia = pontoA.calculaDistancia(pontoB);
    System.out.println("A distancia entre os pontos é: " + distancia);
    }
}
