package exerciciosCaelum;


public class Conta {
    String nome;
    int numero;
    double saldo;
    String dataDeAbertura;

    public void sacar(double valor) {
        this.saldo -= valor;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public double calculaRendimento() {
        return saldo * 0.1;
    }

    public String recuperaDadosParaImpressao() {
       return " Nome: " + this.nome + "\n Numero: " + this.numero + "\n Saldo: " + this.saldo + "\n Data de abertura: " + this.dataDeAbertura; 
    }
}
