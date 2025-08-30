package Ex6;

public class Diretor extends Funcionario {
    private String[] departamentos;

    public Diretor(String nome, String cpf, double salario, String[] departamentos) throws DiretorComMenosDeDoisDepartamentosException {
        super(nome, cpf, salario);
        setDepartamentos(departamentos);
    }

    public void setDepartamentos(String[] departamentos) throws DiretorComMenosDeDoisDepartamentosException {
        if (departamentos == null || departamentos.length < 2) {
            throw new DiretorComMenosDeDoisDepartamentosException("Diretor deve dirigir no mínimo 2 departamentos.");
        }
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
