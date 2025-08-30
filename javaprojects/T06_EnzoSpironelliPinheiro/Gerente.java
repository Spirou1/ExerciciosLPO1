public class Gerente extends Funcionario {
    private Funcionario[] equipe;

    public Gerente(String nome, String cpf, double salario, Funcionario[] equipe) {
        super(nome, cpf, salario);
        this.equipe = equipe;
    }

    @Override
    public double getBonus() {
        return 2 * getSalario() + (equipe != null ? equipe.length * 100 : 0);
    }
}
