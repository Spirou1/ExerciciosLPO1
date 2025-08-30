// Usa10.java
public class Usa10 {
    public static void main (String args[]){
        System.out.println ("Iniciando o programa...");

        System.out.println ("\nInstanciando C_12 sem parametros:");
        // Usa o construtor C_12()
        C_12 objC1 = new C_12();
        System.out.println ("Estado de objC1:\n" + objC1.toString()); // Origem da saída: toString() de C_12

        System.out.println ("\nInstanciando C_12 com parametros (String, float):");
        // Usa o construtor C_12(String, float)
        C_12 objC2 = new C_12("XPTO", 3.141516f);
        System.out.println ("Estado de objC2:\n" + objC2.toString()); // Origem da saída: toString() de C_12

        System.out.println ("\nChamando operacoes na instancia 1 (objC1):");
        objC1.operacao1(); // Origem da saída: operacao1() de C_12
        objC1.operacao2(); // Origem da saída: operacao2() de C_12

        System.out.println ("\nChamando operacoes na instancia 2 (objC2):");
        objC2.operacao1(); // Origem da saída: operacao1() de C_12
        objC2.operacao2(); // Origem da saída: operacao2() de C_12

        System.out.println ("\nInstanciando objeto em referencia para interface (I1):");
        // Demonstração de polimorfismo: um objeto C_12 é referenciado por sua interface I1
        I1 objC3 = new C_12("YSBC", 1.99f); // Este usa o construtor C_12(String, float)
        System.out.println ("Chamando operacoes na referencia para interface (objC3):");
        objC3.operacao1(); // Origem da saída: operacao1() de C_12 (aqui o polimorfismo é evidente)
        // objC3.operacao2(); // Não pode chamar operacao2() diretamente em objC3 porque I1 não tem operacao2()
                              // Você precisaria fazer um downcast para C_12 ou I2 para chamar operacao2()
                              // Ex: ((I2)objC3).operacao2(); ou ((C_12)objC3).operacao2();

        System.out.println ("\n--- Fim do Programa ---");
    }
}