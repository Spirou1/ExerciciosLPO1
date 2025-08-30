// UsaBicicleta.java
class UsaBicicleta {
    public static void main(String[] args) {
        try {
            Bicicleta bike1 = new Bicicleta(10, 20, 5);
            bike1.printStates();

            bike1.setCadencia(-5);

        } catch (RpmInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (VelocidadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (MarchaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Bicicleta bike2 = new Bicicleta(10, 110, 5);
        } catch (RpmInvalidoException | VelocidadeInvalidaException | MarchaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Bicicleta bike3 = new Bicicleta(10, 20, 30);
        } catch (RpmInvalidoException | VelocidadeInvalidaException | MarchaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Bicicleta bike4 = new Bicicleta(10, 20, 10);
            bike4.aumentarVelocidade(90);
        } catch (RpmInvalidoException | VelocidadeInvalidaException | MarchaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}