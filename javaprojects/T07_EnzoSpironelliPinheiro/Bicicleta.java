// Bicicleta.java
public class Bicicleta {
    private int cadencia;
    private int velocidade;
    private int marcha;

    public Bicicleta(int cadenciaInicial, int velocidadeInicial, int marchaInicial) throws RpmInvalidoException, VelocidadeInvalidaException, MarchaInvalidaException {
        setCadencia(cadenciaInicial);
        setVelocidade(velocidadeInicial);
        setMarcha(marchaInicial);
    }

    public void setCadencia(int novoValor) throws RpmInvalidoException {
        if (novoValor < 0) {
            throw new RpmInvalidoException("RPM não pode ser negativo.");
        }
        cadencia = novoValor;
    }

    public void setMarcha(int novoValor) throws MarchaInvalidaException {
        if (novoValor < 0 || novoValor > 24) {
            throw new MarchaInvalidaException("Marcha deve estar entre 0 e 24.");
        }
        marcha = novoValor;
    }

    public void setVelocidade(int novoValor) throws VelocidadeInvalidaException {
        if (novoValor < 0 || novoValor > 100) {
            throw new VelocidadeInvalidaException("Velocidade deve estar entre 0 e 100 km/h.");
        }
        velocidade = novoValor;
    }

    public void mudarCadencia(int novoValor) throws RpmInvalidoException {
        setCadencia(novoValor);
    }

    public void mudarMarcha(int novoValor) throws MarchaInvalidaException {
        setMarcha(novoValor);
    }

    public void aumentarVelocidade(int incremento) throws VelocidadeInvalidaException {
        setVelocidade(velocidade + incremento);
    }

    public void aplicarFreios(int decremento) throws VelocidadeInvalidaException {
        setVelocidade(velocidade - decremento);
    }

    public void printStates() {
        System.out.println("cadencia=" + cadencia + " velocidade=" + velocidade + " marcha=" + marcha);
    }
}