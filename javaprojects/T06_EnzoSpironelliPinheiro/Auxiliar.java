public class Auxiliar extends Funcionario {
    
    public Auxiliar(String nome, String cpf, double salario) {
        super(nome, cpf, salario);
    }

    @Override
    public double getBonus() {
        return this.salario * 0.5;
    }
}
