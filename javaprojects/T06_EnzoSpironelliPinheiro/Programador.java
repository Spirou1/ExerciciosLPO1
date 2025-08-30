public class Programador extends Funcionario{
    
    public Programador(String nome, String cpf, double salario) {
        super(nome, cpf, salario);
    }

    @Override
    public double getBonus() {
        return this.salario * 0.8;
    }
}
