public class Quadrado implements Superficie{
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

    public double area() {
        return lado * lado;
    }
}
