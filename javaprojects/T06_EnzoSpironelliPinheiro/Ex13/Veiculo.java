package Ex13;

public abstract class Veiculo {
    protected String nome;
    protected String marca;
    protected double quilometragem;

    public Veiculo(String nome, String marca, double quilometragem) {
        this.nome = nome;
        this.marca = marca;
        this.quilometragem = quilometragem;
    }

    public String getMarca() {
        return marca;
    }

    public String getNome() {
        return nome;
    }

    public double getQuilometragem() {
        return quilometragem;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setQuilometragem(double quilometragem) {
        this.quilometragem = quilometragem;
    }

    public abstract void andar();
}
