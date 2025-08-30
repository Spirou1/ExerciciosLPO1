package Ex13;

public class Aviao extends VeiculoAereo{
    
    public Aviao(String nome, String marca, double quilometragem, int numeroMotores, double altitudeMax) {
        super(nome, marca, quilometragem, numeroMotores, altitudeMax);
    }

    @Override
    public void andar() {
        System.out.println("Avião " + getNome() + "da marca " + getMarca() + "está voando nos céus");
    }
}
