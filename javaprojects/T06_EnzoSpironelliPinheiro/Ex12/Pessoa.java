package Ex12;

public abstract class Pessoa {
    protected String nome;
    protected String endereco;
    protected int idade;

    public Pessoa(String nome, String endereco, int idade) {
        this.nome = nome;
        this.endereco = endereco;
        this.idade = idade;
    }

    public String getNome() {
        return this.nome;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public int getIdade() {
        return this.idade;
    }

} 
