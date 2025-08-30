package Ex14;

public class Calculador {
    
    public static double somarAreas(CalculaArea[] formas) {
        double somaTotal = 0.0;
        if (formas != null) {
            for(CalculaArea forma : formas) {
                if(forma != null) {
                    somaTotal += forma.area();
                }
            }
        }
        return somaTotal;
    }
}
