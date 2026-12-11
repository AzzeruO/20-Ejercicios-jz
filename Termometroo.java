public class Termometroo {
    public static void main(String[] args) {
        Termometro t = new Termometro(25.0);
        System.out.println(t);
        t.setTemperatura(-300);
        t.setTemperatura(36.5);
        System.out.println(t);
        System.out.println("En Fahrenheit: " + t.aFahrenheit());
    }
}
class Termometro {
    private double temperatura;
    public Termometro(double temperatura) { setTemperatura(temperatura); }
    public Termometro() { this(0); }
    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) {
        if (temperatura < -273.15 || temperatura > 1000) { System.out.println("Temperatura fuera de rango, no se cambia: " + temperatura); return; }
        this.temperatura = temperatura;
    }
    public double aFahrenheit() { return (temperatura * 9 / 5) + 32; }
    public double aKelvin() { return temperatura + 273.15; }
    public String toString() { return "Temperatura: " + temperatura + "°C"; }
}