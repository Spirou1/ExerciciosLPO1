class calc
{
    public static void main (String args[])
    {

        float num1 = Float.parseFloat(args[0]);
        float num2 = Float.parseFloat(args[1]);
        char op = args[2].charAt(0);
        float resultado;

        if (op == '+') 
        {
            resultado = (num1 + num2);
            System.out.println("Resultado: " + resultado);
        }
        else if (op == '-')
        {
            resultado = (num1 - num2);
            System.out.println("Resultado: " + resultado);
        }
        else if (op == '/')
        {
            resultado = (num1 / num2);
            System.out.println("Resultado: " + resultado);
        }
        else if (op == 'X')
        {
            resultado = (num1 * num2);
            System.out.println("Resultado: " + resultado);
        }
    }
}