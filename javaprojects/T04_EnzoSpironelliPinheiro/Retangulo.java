public class Retangulo {

    private double altura, largura;
    
    public Retangulo(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }

    public double area() {
        return largura * altura;
    }

}