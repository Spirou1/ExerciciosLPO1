package exerciciosCaelum;


public class testaConta {
    public static void main(String[] args) {
        Conta novaConta = new Conta();
        novaConta.saldo = 15000.00;
        
        novaConta.depositar(5000);
        System.out.printf("Valor depois do depósito: %.5f\n", novaConta.saldo);
        
        novaConta.sacar(10000);
        System.out.printf("Valor após o saque: %.5f\n", novaConta.saldo);

        System.out.println("Calculo do rendimento da conta: " + novaConta.calculaRendimento());
        System.out.println("-------------------------------");
        System.out.println("Informações da conta: " + novaConta.recuperaDadosParaImpressao());

        Conta c1 = new Conta();
        c1.nome = "Danilo";
        c1.saldo = 100;

        Conta c2 = new Conta();
        c2.nome = "Danilo";
        c2.saldo = 100;

        if (c1 == c2) {
            System.out.println("iguais");
        } else {
            System.out.println("diferentes");		
        }
        //ESSE IF IRA PRINTAR 'DIFERENTES' POIS AS VARIAVEIS C1 E C2 ESTAO APONTANDO PARA ENDEREÇOS DIFERENTES NA MEMORIA

        c2 = c1;
        if (c1 == c2) {
            System.out.println("iguais");
        } else {
            System.out.println("diferentes");		
        }
        //AGORA ESSE IF IRA PRINTAR 'IGUAIS' POIS EU FIZ COM QUE AS VARIAVEIS APONTASSEM PARA O MESMO ENDEREÇO
    }
}
