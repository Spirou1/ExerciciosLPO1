// C_12.java
import java.util.Arrays; // Para usar Arrays.toString em toString()

// C_12 implementa I1 e I2
public class C_12 implements I1, I2 {
    private float[][] atributo3; // Uma matriz de floats
    private C instanciaC; // Agrega um objeto da classe C

    // e. Construtor sem parâmetros de C_12: matriz 2x2 com elementos 0
    public C_12() {
        this.atributo3 = new float[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                this.atributo3[i][j] = 0.0f;
            }
        }
        // Inicializa a instância de C com o construtor padrão (VAZIO, -999.99f)
        this.instanciaC = new C();
        System.out.println("C_12: Construtor padrão C_12() chamado. Matriz 2x2 com zeros e nova C().");
    }

    // e. NOVO Construtor de C_12 com parâmetros (String, float) para atender Usa10.java
    // Este construtor agora lida com a lógica de matriz 3x3 com uns,
    // e usa os parâmetros para criar a instância agregada de C.
    public C_12(String p1, float p2) {
        this.atributo3 = new float[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.atributo3[i][j] = 1.0f;
            }
        }
        // Usa os parâmetros para criar a instância de C
        this.instanciaC = new C(p1, p2);
        System.out.println("C_12: Construtor C_12(String, float) chamado. Matriz 3x3 com uns e C(" + p1 + ", " + p2 + ").");
    }


    // a. Implementação de operacao1() de I1
    @Override
    public void operacao1() {
        System.out.println("\n--- C_12: Método operacao1() chamado ---");
        System.out.println("Passou por operacao1().");
        System.out.println("Valores dos atributos do objeto C_12:");
        System.out.println("  Atributo3 (matriz): " + Arrays.deepToString(atributo3));
        if (instanciaC != null) {
            System.out.println("  Instância de C (agregada): " + instanciaC.toString());
        } else {
            System.out.println("  Instância de C (agregada): NULO");
        }
    }

    // b. Implementação de operacao2() de I2
    @Override
    public void operacao2() {
        System.out.println("\n--- C_12: Método operacao2() chamado ---");
        System.out.println("Passou por operacao2().");
    }

    // Getters para os atributos
    public float[][] getAtributo3() {
        return atributo3;
    }

    public C getInstanciaC() {
        return instanciaC;
    }

    @Override
    public String toString() {
        return "C_12 {\n  atributo3=" + Arrays.deepToString(atributo3) + ",\n  instanciaC=" + instanciaC + "\n}";
    }
}