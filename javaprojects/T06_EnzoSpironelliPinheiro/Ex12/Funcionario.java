package Ex12;

public class Funcionario extends Pessoa {
    private String numMatricula;
    private String cargo;
    private int ramal;
    private double salario;
    
    public Funcionario(String nome, String endereco, int idade, String numMatricula, int ramal, String cargo, double salario) {
        super(nome, endereco, idade);
        this.numMatricula = numMatricula;
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getNumMatricula() {
        return numMatricula;
    }

    public void setNumMatricula(String numMatricula) {
        this.numMatricula = numMatricula;
    }

    public int getRamal() {
        return ramal;
    }

    public void setRamal(int ramal) {
        this.ramal = ramal;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    
}
