package Ex13;
import java.util.Scanner;

public class TestaVeiculos {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        while (true) {
            System.out.println("Selecione um tipo de veículo para criar: \n1 - Veiculo Terrestre \n2 - Veiculo Aquatico \n3 - Veiculo Aereo");
            int op = s.nextInt();
            s.nextLine();
            s.close();

            switch (op) {
                case 1:
                Carro meuCarroDeVerdade = new Carro("Fusca", "VW", 150000, 4, "4x2", "Gasolina");
                meuCarroDeVerdade.andar();
                break;

                case 2:
                Barco meuBarcoDeVerdade = new Barco("Iate", "Sei la", 150000, 50, 1000000);
                meuBarcoDeVerdade.andar();
                break;

                case 3:
                Aviao meuAviaoDeVerdade = new Aviao("Aviao gigante", "Embraer", 15000, 4, 30000);
                meuAviaoDeVerdade.andar();
                break;

                default:
                System.out.println("Insira uma opcao valida!");
                continue;
            }
        }
    }
}
