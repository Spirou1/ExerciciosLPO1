// ProgramaPrincipal.java
package Ex3;

public class Testa {
    public static void main(String[] args) {
        // Caso de sucesso
        try {
            Retangulo retangulo1 = new Retangulo(10, 5);
            System.out.println("Área do retângulo 1: " + retangulo1.area());
        } catch (LadoInvalidoException e) {
            System.out.println("Erro ao criar retângulo 1: " + e.getMessage());
        }

        System.out.println("---");

        // Caso com base negativa (lança exceção)
        try {
            Retangulo retangulo2 = new Retangulo(-2, 5);
            System.out.println("Área do retângulo 2: " + retangulo2.area());
        } catch (LadoInvalidoException e) {
            System.out.println("Erro ao criar retângulo 2: " + e.getMessage());
        }

        System.out.println("---");

        // Caso com altura negativa (lança exceção)
        try {
            Retangulo retangulo3 = new Retangulo(10, -3);
            System.out.println("Área do retângulo 3: " + retangulo3.area());
        } catch (LadoInvalidoException e) {
            System.out.println("Erro ao criar retângulo 3: " + e.getMessage());
        }
    }
}