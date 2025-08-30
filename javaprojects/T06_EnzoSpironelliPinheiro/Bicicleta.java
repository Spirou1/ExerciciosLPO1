public abstract class Bicicleta {
    protected int cadencia, velocidade, marcha = 0;

    public Bicicleta(int cadencia, int velocidade, int marcha) {
        this.cadencia = cadencia;
        this.velocidade = velocidade;
        this.marcha = marcha;
    }

    public int getCadencia() {
        return this.cadencia;
    }

    public int getVelocidade() {
        return this.velocidade;
    }

    public int getMarcha() {
        return this.marcha;
    }

    public abstract int mudarCadencia();

    public abstract int mudarMarcha();

    public abstract int aumentarVelocidade();

    public abstract void aplicarFreios();

    public abstract void imprimirEstados();
}
