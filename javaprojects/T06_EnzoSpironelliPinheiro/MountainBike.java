import java.util.Scanner;

public class MountainBike extends Bicicleta {
    private String nome;
    private int tipoPneu = 2;
    Scanner s = new Scanner(System.in);

    public String getNome() {
        return this.nome;
    }

    public MountainBike(int cadencia, int velocidade, int marcha, String nome, int tipoPneu) {
        super(cadencia, velocidade, marcha);
    }

    @Override
    public int mudarCadencia() {
        System.out.println("Selecione uma cadencia de 1 a 5");
        cadencia = s.nextInt();
        s.nextLine();
        return cadencia;
    }

    @Override
    public int mudarMarcha() {
        System.out.println("Selecione uma marcha: ");
        marcha = s.nextInt();
        s.nextLine();
        return marcha;
    }

    @Override
    public int aumentarVelocidade() {
        System.out.println("Digite quanto você quer acelerar: ");
        int aumento = s.nextInt();
        s.nextLine();
        return velocidade + aumento;
    }

    @Override
    public void aplicarFreios() {
        velocidade = 0;
    }

    @Override
    public void imprimirEstados() {
        System.out.println("Velocidade: " + velocidade + "\nMarcha: " + marcha + "\nCadencia: " + cadencia + "Tipo do pneu: " + tipoPneu);
    }
}
