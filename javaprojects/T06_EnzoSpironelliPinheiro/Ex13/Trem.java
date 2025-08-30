package Ex13;

public class Trem extends VeiculoTerrestre{
    public Trem(String nome, String marca, double quilometragem, int numeroRodas, String tracao, String combustivel) {
        super(nome, marca, quilometragem, numeroRodas, tracao, combustivel);
        System.out.println("Trem: Objeto " + nome + " (" + marca + ") criado.");
    }

    @Override
    public void andar() {
        System.out.println("Trem " + getNome() + "da marca " + getMarca() + "está andando nas linhas de trem");
    }
}
