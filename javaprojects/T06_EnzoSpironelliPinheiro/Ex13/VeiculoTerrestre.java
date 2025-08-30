package Ex13;

public abstract class VeiculoTerrestre extends Veiculo {
    protected int numeroRodas;
    protected String tracao;
    protected String combustivel;

    public VeiculoTerrestre(String nome, String marca, double quilometragem, int numeroRodas, String tracao, String combustivel) {
        super(nome, marca, quilometragem);
        this.numeroRodas = numeroRodas;
        this.tracao = tracao;
        this.combustivel = combustivel;
    }

    public int getNumeroRodas() {
        return numeroRodas;
    }

    public String getTracao() {
        return tracao;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setNumeroRodas(int numeroRodas) {
        this.numeroRodas = numeroRodas;
    }

    public void setTracao(String tracao) {
        this.tracao = tracao;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }

    public abstract void andar();
}
