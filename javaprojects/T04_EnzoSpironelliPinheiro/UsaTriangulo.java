import java.util.Scanner;


public class UsaTriangulo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int lado1, lado2, lado3;

        System.out.println("Digite a medida do primeiro lado do triangulo: ");
        lado1 = s.nextInt();
        System.out.println("Digite a medida do segundo lado do triangulo: ");
        lado2 = s.nextInt();
        System.out.println("Digite a medida do terceiro lado do triangulo: ");
        lado3 = s.nextInt();

        Triangulo triangulo = new Triangulo(lado1, lado2, lado3);
        
        if (triangulo.ehEquilatero()) {
            System.out.println("O triângulo é equilátero!");
        } else if (triangulo.ehIsosceles()) {
            System.out.println("O triângulo é isosceles!");
        } else if (triangulo.ehEscaleno()) {
            System.out.println("O triângulo é escaleno!");
        }

        s.close();

    }
}