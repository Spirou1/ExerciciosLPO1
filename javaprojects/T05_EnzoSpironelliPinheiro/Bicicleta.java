public class Bicicleta {
    private double velocidade = 0.0;
    private int marcha = 1;
    private int marchaMax;
    
    //construtores
    public Bicicleta(int marchaMax) {
        this.marchaMax = marchaMax;
        this.velocidade = 0.0;
        this.marcha = 1;
    }

    public Bicicleta() {
        this(18);
    }
    
    public void mudarMarcha(int novoValor){
        if (novoValor >= 1 && novoValor <= marchaMax) {
        marcha = novoValor;
        } else {
            System.out.printf("A marcha não pode ser alterada!");
        }
    }
   
    public void pedalar(int pedalada, double forca){
        if(pedalada>0 && forca >0)
            velocidade = velocidade + pedalada*forca;
    }
    
    public void frear(double forca){
        if((velocidade - forca*velocidade)>=0)
            velocidade = velocidade - forca*velocidade;
        else
            velocidade=0;
        
    }
    
    public void imprimeEstado(){
        System.out.println(
            "velocidade="+velocidade+
            " marcha="+marcha);
    }
}