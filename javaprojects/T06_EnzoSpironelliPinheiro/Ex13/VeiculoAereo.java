package Ex13;

public abstract class VeiculoAereo extends Veiculo{
    protected int numeroMotores;
    protected double altitudeMax;
    

    public VeiculoAereo(String nome, String marca, double quilometragem, int numeroMotores, double altitudeMax) {
        super(nome, marca, quilometragem);
        this.numeroMotores = numeroMotores;
        this.altitudeMax = altitudeMax;
    }

    public int getNumeroMotores() {
        return numeroMotores;
    }

    public double getAltitudeMax() {
        return altitudeMax;
    }

    public void setNumeroMotores(int numeroMotores) {
        this.numeroMotores = numeroMotores;
    }

    public void setAltitudeMax(double altitudeMax) {
        this.altitudeMax = altitudeMax;
    }

    public abstract void andar();
}
