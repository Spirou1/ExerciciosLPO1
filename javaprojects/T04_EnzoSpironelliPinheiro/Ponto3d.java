public class Ponto3d {
    private int x, y, z, cor, intensidade;
    
    public Ponto3d(int x, int y, int z, int cor,  int intensidade) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.cor = cor;
        this.intensidade = intensidade;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public int getCor() {
        return cor;
    }

    public int getIntensidade() {
        return intensidade;
    }

    public void setCoord(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void setXYZ(int cor) {
        this.cor = cor;
    }

    protected void setIntensidade(int intensidade) {
        this.intensidade = intensidade;
    }

    protected double calculaDistancia(Ponto3d p) {
        int dx = this.x - p.getX();
        int dy = this.y - p.getY();
        int dz = this.z - p.getZ();

        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
}