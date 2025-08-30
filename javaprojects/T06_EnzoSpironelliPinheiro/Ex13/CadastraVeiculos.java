
package Ex13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CadastraVeiculos {
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Sistema de Cadastro e Teste de Veículos");

        System.out.print("Quantos veículos você deseja informar? ");
        int numVeiculos = obterInteiroValido();
        if (numVeiculos <= 0) {
            System.out.println("Nenhum veículo será cadastrado.");
            return;
        }

        Veiculo[] listaDeVeiculos = new Veiculo[numVeiculos];
        int veiculosCadastrados = 0;

        while (veiculosCadastrados < numVeiculos) {
            System.out.println("\nCadastro do Veículo #" + (veiculosCadastrados + 1));
            System.out.println("Selecione o tipo de veículo:");
            System.out.println("1 - Carro");
            System.out.println("2 - Trem");
            System.out.println("3 - Avião");
            System.out.println("4 - Barco");
            System.out.print("Escolha uma opção: ");

            int op = obterInteiroValido();
            if (op < 1 || op > 4) {
                System.out.println("Opção inválida.");
                continue;
            }

            System.out.print("Nome do veículo: ");
            String nome = s.nextLine();
            System.out.print("Marca do veículo: ");
            String marca = s.nextLine();
            System.out.print("Quilometragem: ");
            double quilometragem = obterDoubleValido();

            Veiculo novoVeiculo = null;

            switch (op) {
                case 1:
                    System.out.print("Número de Rodas: ");
                    int numRodasCarro = obterInteiroValido();
                    System.out.print("Tração: ");
                    String tracaoCarro = s.nextLine();
                    System.out.print("Combustível: ");
                    String combustivelCarro = s.nextLine();
                    novoVeiculo = new Carro(nome, marca, quilometragem, numRodasCarro, tracaoCarro, combustivelCarro);
                    break;
                case 2:
                    System.out.print("Número de Rodas: ");
                    int numRodasTrem = obterInteiroValido();
                    System.out.print("Tração: ");
                    String tracaoTrem = s.nextLine();
                    System.out.print("Combustível: ");
                    String combustivelTrem = s.nextLine();
                    novoVeiculo = new Trem(nome, marca, quilometragem, numRodasTrem, tracaoTrem, combustivelTrem);
                    break;
                case 3:
                    System.out.print("Número de Motores: ");
                    int numMotoresAviao = obterInteiroValido();
                    System.out.print("Altitude Máxima (metros): ");
                    double altitudeMaxAviao = obterDoubleValido();
                    novoVeiculo = new Aviao(nome, marca, quilometragem, numMotoresAviao, altitudeMaxAviao);
                    break;
                case 4:
                    System.out.print("Tripulação Máxima: ");
                    int tripulacaoBarco = obterInteiroValido();
                    System.out.print("Peso (toneladas): ");
                    double pesoBarco = obterDoubleValido();
                    novoVeiculo = new Barco(nome, marca, quilometragem, tripulacaoBarco, pesoBarco);
                    break;
            }

            listaDeVeiculos[veiculosCadastrados] = novoVeiculo;
            veiculosCadastrados++;
            System.out.println("Veículo cadastrado.");
        }

        System.out.println("\n--- Movimento dos Veículos ---");
        for (int i = 0; i < veiculosCadastrados; i++) {
            System.out.println("Veículo " + (i + 1) + ": " + listaDeVeiculos[i].getNome());
            listaDeVeiculos[i].andar();
        }
        
        s.close();
        System.out.println("\nPrograma Finalizado.");
    }

    private static int obterInteiroValido() {
        while (true) {
            try {
                int valor = s.nextInt();
                s.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
                s.nextLine();
            }
        }
    }

    private static double obterDoubleValido() {
        while (true) {
            try {
                double valor = s.nextDouble();
                s.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Digite um número decimal: ");
                s.nextLine();
            }
        }
    }
}