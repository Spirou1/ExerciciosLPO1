public class Diretor extends Funcionario {
    private String[] departamentos;

    public Diretor(String nome, String cpf, double salario, String[] departamentos) {
        super(nome, cpf, salario);
        this.departamentos = departamentos;
    }

    @Override
    public double getBonus() {
        return 4 * getSalario() + (departamentos != null ? departamentos.length * 3000 : 0);
    }

    public String[] getDepartamentos() {
        return this.departamentos;
    }
}
