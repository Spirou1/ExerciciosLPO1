public class UsaBicicleta {
    public static void main(String[] args) {
        
        Corrida corrida = new Corrida(4, 20, 3, "Bike corrida");

        MountainBike mountainBike = new MountainBike(3, 30, 40, "Mountain bike", 2);

        Tandem tandem = new Tandem(02, 40, 30, "Bike tandem", 4);

        corrida.mudarCadencia();
        corrida.aumentarVelocidade();
        
        mountainBike.aumentarVelocidade();
        mountainBike.mudarCadencia();

        tandem.aumentarVelocidade();
        tandem.mudarCadencia();
    }
}
