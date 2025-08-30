public class SistemaRH {

    public static void main(String[] args) {
        
        Analista analista1 = new Analista("Mariana Luz", "111.222.333-44", 4500.00);
        Analista analista2 = new Analista("Pedro Rocha", "222.333.444-55", 4800.00);

        Programador programador1 = new Programador("Lucas Code", "333.444.555-66", 5500.00);
        Programador programador2 = new Programador("Julia Dev", "444.555.666-77", 5800.00);

        Auxiliar auxiliar1 = new Auxiliar("Marta Dias", "555.666.777-88", 1800.00);
        Auxiliar auxiliar2 = new Auxiliar("Ricardo Santos", "666.777.888-99", 1900.00);

      
        Funcionario[] equipeGerente1 = {analista1, programador1, auxiliar1};
        Funcionario[] equipeGerente2 = {analista2, programador2, auxiliar2};

        Gerente gerente1 = new Gerente("Fernanda Gesta", "777.888.999-00", 9000.00, equipeGerente1);
        Gerente gerente2 = new Gerente("Thiago Lider", "888.999.000-11", 9500.00, equipeGerente2);

        String[] departamentosDiretor1 = {"Financeiro", "RH", "Administrativo"};
        String[] departamentosDiretor2 = {"Marketing", "Vendas"};

        Diretor diretor1 = new Diretor("Roberto Chefe", "000.111.222-33", 15000.00, departamentosDiretor1);
        Diretor diretor2 = new Diretor("Patricia Exec", "111.000.222-33", 16000.00, departamentosDiretor2);


        Funcionario[] listaFuncionarios = {
            analista1,
            analista2,
            programador1,
            programador2,
            auxiliar1,
            auxiliar2,
            gerente1,
            gerente2,
            diretor1,
            diretor2
        };

        imprimeRelatorio(listaFuncionarios);
    }

    public static void imprimeRelatorio(Funcionario[] listaFuncionarios) {
        System.out.println("--- Relatório de Funcionários ---");
        System.out.println("---------------------------------");

        for (Funcionario f : listaFuncionarios) {
            System.out.println("Tipo: " + f.getClass().getSimpleName()); // Ex: "Gerente", "Analista"
            System.out.println("Nome: " + f.getNome());
            System.out.println("Salário Base: R$" + String.format("%.2f", f.getSalario()));
            System.out.println("Bônus Anual: R$" + String.format("%.2f", f.getBonus())); // Polimorfismo aqui!
            System.out.println("---------------------------------");
        }
        System.out.println("--- Fim do Relatório ---");
    }
}