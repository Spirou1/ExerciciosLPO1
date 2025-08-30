public class TestaSuperficie {
    public static void main(String[] args) {
        
        Superficie quadrado1 = new Quadrado(5);
        System.out.println("Criado Quadrado com lado 5.");

        Superficie circunferencia1 = new Circunferencia(5.6);
        System.out.println("Criada Circunferência com raio 5.6");

        System.out.println("\n--- Calculando Áreas ---");

        System.out.print("Área do meu Quadrado: ");
        System.out.println(quadrado1.area());

        System.out.print("Área da minha Circunferência: ");
        System.out.println(circunferencia1.area());

    }
}
