public class UsaRetangulo {
    public static void main(String[] args) {
        
        Retangulo retangulo = new Retangulo(40, 50);
        
        double area = retangulo.area();

        System.out.println("A area do meu retângulo é = " + area);
    }
}