public class Conversao {
    
    public static double converteCelsiusFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    public static double converteFahrenheitCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    public static double converteCelsiusKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double converteFahrenheitKelvin(double fahrenheit) {
        return ((fahrenheit - 32) * 5 / 9) + 273.15;
    }

    public static double convertKelvinFahrenheit(double kelvin) {
        return ((kelvin - 273.15) * 9 / 5) + 32;
    }
}