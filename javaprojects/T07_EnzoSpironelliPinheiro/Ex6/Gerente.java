package Ex6;

public class Gerente extends Funcionario {
    private Funcionario[] equipe;

    public Gerente(String nome, String cpf, double salario, Funcionario[] equipe) throws GerenteComMenosDeCincoFuncionariosException {
        super(nome, cpf, salario);
        setEquipe(equipe);
    }

    public void setEquipe(Funcionario[] equipe) throws GerenteComMenosDeCincoFuncionariosException {
        if (equipe == null || equipe.length < 5) {
            throw new GerenteComMenosDeCincoFuncionariosException("Gerente deve ter no mínimo 5 funcionários na equipe.");
        }
        this.equipe = equipe;
    }

    @Override
    public double getBonus() {
        return 2 * getSalario() + (equipe != null ? equipe.length * 100 : 0);
    }

    public Funcionario[] getEquipe() {
        return this.equipe;
    }
}
