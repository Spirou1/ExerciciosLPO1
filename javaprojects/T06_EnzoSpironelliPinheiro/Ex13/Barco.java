package Ex13;

public class Barco extends VeiculoAquatico{
    
    public Barco(String nome, String marca, double quilometragem, int tripulacao, double peso) {
        super(nome, marca, quilometragem, tripulacao, peso);
    }

    public void andar() {
        System.out.println("Barco " + getNome() + "da marca " + getMarca() + "está navegando pelos mares");
    }
}
