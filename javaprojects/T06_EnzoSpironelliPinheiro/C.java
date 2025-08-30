public class C{
    private String atributo1;
    private float atributo2;
    
    public C() {
        this.atributo1 = "VAZIO";
        this.atributo2 = -999.99f;
    }
        
    public C(String p1, float p2) {
        this.atributo1 = p1;
        this.atributo2 = p2;
    }

    public String getAtributo1() {
        return this.atributo1;
    }

    public float getAtributo2() {
        return this.atributo2;
    }

}

