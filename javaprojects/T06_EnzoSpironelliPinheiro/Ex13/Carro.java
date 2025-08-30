package Ex13;

public class Carro extends VeiculoTerrestre {
    
    public Carro(String nome, String marca, double quilometragem, int numeroRodas, String tracao, String combustivel) {
        super(nome, marca, quilometragem, numeroRodas, tracao, combustivel);
        System.out.println("Carro: Objeto " + nome + " (" + marca + ") criado.");
    }

    @Override
    public void andar() {
        System.out.println("Carro " + getNome() + "da marca " + getMarca() + "está andando na estrada");
    }
}
