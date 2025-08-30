public class Ponto2d {

    private double x, y;
    
    public Ponto2d(double x, double y) {
        this.x = x;
        this.y = y;
    }  

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double calculaDistancia(Ponto2d outroPonto) {
        double dx = this.x - outroPonto.getX();
        double dy = this.y - outroPonto.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}