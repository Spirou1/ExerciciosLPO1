public class Quadrado {
    private int lado;

    public Quadrado (int lado) {
        this.lado = lado;
    } 

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    public int areaQuadrado() {
        return lado * lado;
    }

    public int perimetroQuadrado() {
        return 4 * lado;
    }
}