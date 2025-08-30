// Retangulo.java
package Ex3;

public class Retangulo implements CalculaArea {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) throws LadoInvalidoException {
        if (base < 0 || altura < 0) {
            throw new LadoInvalidoException("Base e altura não podem ser negativas.");
        }
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}