public class Convertidor {
    public static void main(String[] args) {
        System.out.println("25°C a F: " + ConvertidorUnidades.celsiusAFahrenheit(25));
        System.out.println("77°F a C: " + ConvertidorUnidades.fahrenheitACelsius(77));
        System.out.println("1000m a Millas: " + ConvertidorUnidades.metrosAMillas(1000));
        System.out.println("70kg a Libras: " + ConvertidorUnidades.kilogramosALibras(70));
    }
}
class ConvertidorUnidades {
    public static final double MILLA_EN_METROS = 1609.34;
    public static final double LIBRA_EN_KG = 0.453592;
    private ConvertidorUnidades() {}
    public static double celsiusAFahrenheit(double c) {
        if (c < -273.15) throw new IllegalArgumentException("Debajo del cero absoluto");
        return (c * 9 / 5) + 32;
    }
    public static double fahrenheitACelsius(double f) {
        double c = (f - 32) * 5 / 9;
        if (c < -273.15) throw new IllegalArgumentException("Debajo del cero absoluto");
        return c;
    }
    public static double metrosAMillas(double m) { return m / MILLA_EN_METROS; }
    public static double millasAMetros(double mi) { return mi * MILLA_EN_METROS; }
    public static double kilogramosALibras(double kg) { return kg / LIBRA_EN_KG; }
    public static double librasAKilogramos(double lb) { return lb * LIBRA_EN_KG; }
}