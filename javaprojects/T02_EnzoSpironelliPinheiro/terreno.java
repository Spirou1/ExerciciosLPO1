import java.util.Scanner;

class terreno
{
    public static void main (String args[])
    {
        int area, perimetro;
        
        Scanner s = new Scanner (System.in);
        System.out.println("Insira a largura: ");
        int a = s.nextInt();
        System.out.println("Insira o comprimento: ");
        int b = s.nextInt();
        area = (a * b);
        perimetro = 2 * (a + b);

        System.out.println("A área é: " + area);
        System.out.println("O perímetro é: " + perimetro);
    }
}