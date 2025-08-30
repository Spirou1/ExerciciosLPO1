package Ex13;

public abstract class VeiculoAquatico extends Veiculo {
    protected double peso;
    protected int tripulacao;

    public VeiculoAquatico(String nome, String marca, double quilometragem, int tripulacao, double peso) {
        super(nome, marca, quilometragem);
        this.tripulacao = tripulacao;
        this.peso = peso;
    }

    public int getTripulacao() {
        return tripulacao;
    }

    public double getPeso() {
        return peso;
    }

    public void setTripulacao(int tripulacao) {
        this.tripulacao = tripulacao;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public abstract void andar();
}
