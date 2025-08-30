package Ex14;

public class Testa {
    public static void main(String[] args) {
        System.out.println("Testando a soma das areas: ");

        Retangulo retangulo1 = new Retangulo(5.0, 10.0);   
        Triangulo triangulo1 = new Triangulo(4.0, 6.0);    
        Circunferencia circulo1 = new Circunferencia(2.0); 
        Retangulo retangulo2 = new Retangulo(3.0, 7.0);

        CalculaArea[] minhasFormas = new CalculaArea[4];
        minhasFormas[0] = retangulo1;
        minhasFormas[1] = retangulo2;
        minhasFormas[2] = circulo1;
        minhasFormas[3] = triangulo1;

        double totalArea = Calculador.somarAreas(minhasFormas);
        System.out.printf("A soma total das áreas é: %.2f%n", totalArea);
    }
}
