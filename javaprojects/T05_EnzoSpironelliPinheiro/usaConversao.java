import java.util.Scanner;

public class usaConversao {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int opcao;

        while(true) {
            
            System.out.println("Digite a opção de conversão que deseja: ");
            System.out.println(" 1 - Celsius para Fahrenheit \n 2 - Fahrenheit para Celsius \n 3 - Celsius para Kelvin \n 4 - Fahrenheit para Kelvin \n 5 - Kelvin para Fahrenheit \n 6 - Para sair");
            opcao = s.nextInt();
            
            switch(opcao) {
                case 1: 
                System.out.println("Digite o valor em Celsius: ");
                double celsius = s.nextDouble();
                System.out.printf("%.2f em Celsius equivale a %.2f em Fahrenheit!\n", celsius, Conversao.converteCelsiusFahrenheit(celsius));
                break;

                case 2:
                System.out.println("Digite o valor em Fahrenheit: ");
                double fahrenheit = s.nextDouble();
                System.out.printf("%.2f em Fahrenheit equivale a %.2f em Celsius!\n", fahrenheit, Conversao.converteFahrenheitCelsius(fahrenheit));
                break;

                case 3: 
                System.out.println("Digite o valor em Celsius: ");
                celsius = s.nextDouble();
                System.out.printf("%.2f em Celsius equivale a %.2f em Kelvin!\n", celsius, Conversao.converteCelsiusKelvin(celsius));
                break;

                case 4:
                System.out.println("Digite o valor em Fahrenheit: ");
                fahrenheit = s.nextDouble();
                System.out.printf("%.2f em Fahrenheit equivale a %.2f em Kelvin!\n", fahrenheit, Conversao.converteFahrenheitKelvin(fahrenheit));
                break;

                case 5:
                System.out.println("Digite o valor em Kelvin: ");
                double kelvin = s.nextDouble();
                System.out.printf("%.2f em Kelvin equivale a %.2f em Fahrenheit!\n", kelvin, Conversao.convertKelvinFahrenheit(kelvin));
                break;

                case 6: 
                System.out.println("Saindo...");
                s.close();
                return;

                default: 
                System.out.println("Opção inválida!");
            }
        }
    }
}