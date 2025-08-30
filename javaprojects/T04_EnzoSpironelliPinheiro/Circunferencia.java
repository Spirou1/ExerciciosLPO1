public class Circunferencia {
    private double raio;

    public Circunferencia(double raio) {
        this.raio = raio;
    } 

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double calculaArea(double raio) {
        return Math.PI * raio * raio;
    }
}