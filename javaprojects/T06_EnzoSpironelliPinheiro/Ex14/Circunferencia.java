package Ex14;

public class Circunferencia implements CalculaArea {
    private double raio;

    public Circunferencia(double raio) {
        this.raio = raio;
    }

    @Override
    public double area() {
        return Math.PI * raio * raio;
    }
}
