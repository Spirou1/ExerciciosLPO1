package Ex6;

// TesteFuncionarios.java
public class TesteFuncionarios {
    public static void main(String[] args) {
        // Testando Gerente com equipe válida
        try {
            // Correção: Instanciar Gerente ou Diretor, não Funcionario
            Funcionario[] equipeValida = new Funcionario[5];
            equipeValida[0] = new Gerente("Subgerente 1", "111.111.111-01", 2500, new Funcionario[5]); // Exemplo
            equipeValida[1] = new Gerente("Subgerente 2", "111.111.111-02", 2500, new Funcionario[5]); // Exemplo
            equipeValida[2] = new Gerente("Subgerente 3", "111.111.111-03", 2500, new Funcionario[5]); // Exemplo
            equipeValida[3] = new Gerente("Subgerente 4", "111.111.111-04", 2500, new Funcionario[5]); // Exemplo
            equipeValida[4] = new Gerente("Subgerente 5", "111.111.111-05", 2500, new Funcionario[5]); // Exemplo

            Gerente gerente1 = new Gerente("Ana", "123.456.789-00", 5000, equipeValida);
            System.out.println("Gerente " + gerente1.getNome() + " criado com sucesso. Bônus: " + gerente1.getBonus());
        } catch (GerenteComMenosDeCincoFuncionariosException e) {
            System.out.println("Erro ao criar gerente: " + e.getMessage());
        }

        System.out.println("--------------------");

        // Testando Gerente com equipe inválida (menor que 5) no construtor
        try {
            // Correção: Instanciar Gerente ou Diretor, não Funcionario
            Funcionario[] equipeInvalida = new Funcionario[3];
            equipeInvalida[0] = new Gerente("Subgerente A", "222.222.222-01", 2000, new Funcionario[5]);
            equipeInvalida[1] = new Gerente("Subgerente B", "222.222.222-02", 2000, new Funcionario[5]);
            equipeInvalida[2] = new Gerente("Subgerente C", "222.222.222-03", 2000, new Funcionario[5]);

            Gerente gerente2 = new Gerente("Carlos", "987.654.321-00", 4500, equipeInvalida);
            System.out.println("Gerente " + gerente2.getNome() + " criado com sucesso. Bônus: " + gerente2.getBonus());
        } catch (GerenteComMenosDeCincoFuncionariosException e) {
            System.out.println("Erro ao criar gerente: " + e.getMessage());
        }

        System.out.println("--------------------");

        // Testando Gerente e setando equipe inválida
        try {
            // Correção: Instanciar Gerente ou Diretor, não Funcionario
            Funcionario[] equipeInicial = new Funcionario[5];
            equipeInicial[0] = new Gerente("Subgerente X", "333.333.333-01", 2200, new Funcionario[5]);
            equipeInicial[1] = new Gerente("Subgerente Y", "333.333.333-02", 2200, new Funcionario[5]);
            equipeInicial[2] = new Gerente("Subgerente Z", "333.333.333-03", 2200, new Funcionario[5]);
            equipeInicial[3] = new Gerente("Subgerente W", "333.333.333-04", 2200, new Funcionario[5]);
            equipeInicial[4] = new Gerente("Subgerente V", "333.333.333-05", 2200, new Funcionario[5]);

            Gerente gerente3 = new Gerente("Mariana", "111.222.333-44", 5500, equipeInicial);
            System.out.println("Gerente " + gerente3.getNome() + " criado com sucesso. Bônus: " + gerente3.getBonus());

            Funcionario[] novaEquipeInvalida = new Funcionario[2];
            // Para exemplo, preenchendo com objetos válidos para o tipo Funcionario
            novaEquipeInvalida[0] = new Gerente("Subgerente D", "444.444.444-01", 1900, new Funcionario[5]);
            novaEquipeInvalida[1] = new Gerente("Subgerente E", "444.444.444-02", 1900, new Funcionario[5]);

            gerente3.setEquipe(novaEquipeInvalida); // Tentando setar equipe inválida
            System.out.println("Equipe do gerente " + gerente3.getNome() + " alterada com sucesso.");
        } catch (GerenteComMenosDeCincoFuncionariosException e) {
            System.out.println("Erro ao alterar equipe do gerente: " + e.getMessage());
        }

        System.out.println("--------------------");

        // Testando Diretor com departamentos válidos (NÃO HOUVE MUDANÇA)
        try {
            String[] departamentosValidos = {"Vendas", "Marketing"};
            Diretor diretor1 = new Diretor("João", "444.555.666-77", 10000, departamentosValidos);
            System.out.println("Diretor " + diretor1.getNome() + " criado com sucesso. Bônus: " + diretor1.getBonus());
        } catch (DiretorComMenosDeDoisDepartamentosException e) {
            System.out.println("Erro ao criar diretor: " + e.getMessage());
        }

        System.out.println("--------------------");

        // Testando Diretor com departamentos inválidos (menor que 2) no construtor (NÃO HOUVE MUDANÇA)
        try {
            String[] departamentosInvalidos = {"RH"};
            Diretor diretor2 = new Diretor("Maria", "777.888.999-00", 9000, departamentosInvalidos);
            System.out.println("Diretor " + diretor2.getNome() + " criado com sucesso. Bônus: " + diretor2.getBonus());
        } catch (DiretorComMenosDeDoisDepartamentosException e) {
            System.out.println("Erro ao criar diretor: " + e.getMessage());
        }

        System.out.println("--------------------");

        // Testando Diretor e setando departamentos inválidos (NÃO HOUVE MUDANÇA)
        try {
            String[] departamentosIniciais = {"TI", "Financeiro"};
            Diretor diretor3 = new Diretor("Pedro", "000.111.222-33", 11000, departamentosIniciais);
            System.out.println("Diretor " + diretor3.getNome() + " criado com sucesso. Bônus: " + diretor3.getBonus());

            String[] novosDepartamentosInvalidos = {"P&D"};
            diretor3.setDepartamentos(novosDepartamentosInvalidos); // Tentando setar departamentos inválidos
            System.out.println("Departamentos do diretor " + diretor3.getNome() + " alterados com sucesso.");
        } catch (DiretorComMenosDeDoisDepartamentosException e) {
            System.out.println("Erro ao alterar departamentos do diretor: " + e.getMessage());
        }
    }
}
