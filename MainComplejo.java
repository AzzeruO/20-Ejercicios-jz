public class MainComplejo {
    public static void main(String[] args) {
        NumeroComplejo a = new NumeroComplejo(3, 2);
        NumeroComplejo b = new NumeroComplejo(1, -4);
        System.out.println("Suma: " + a.sumar(b));
        System.out.println("Resta: " + a.restar(b));
        System.out.println("Multiplicación: " + a.multiplicar(b));
        System.out.println("Módulo de a: " + a.calcularModulo());
        System.out.println("a sigue igual (inmutable): " + a);
    }
}
class NumeroComplejo {
    private final double real;
    private final double imaginario;
    public NumeroComplejo(double real, double imaginario) { this.real = real; this.imaginario = imaginario; }
    public NumeroComplejo(double real) { this(real, 0); }
    public NumeroComplejo() { this(0, 0); }
    public NumeroComplejo sumar(NumeroComplejo otro) { return new NumeroComplejo(real + otro.real, imaginario + otro.imaginario); }
    public NumeroComplejo restar(NumeroComplejo otro) { return new NumeroComplejo(real - otro.real, imaginario - otro.imaginario); }
    public NumeroComplejo multiplicar(NumeroComplejo otro) {
        double r = real * otro.real - imaginario * otro.imaginario;
        double i = real * otro.imaginario + imaginario * otro.real;
        return new NumeroComplejo(r, i);
    }
    public double calcularModulo() { return Math.sqrt(real * real + imaginario * imaginario); }
    public String toString() {
        if (imaginario >= 0) return real + " + " + imaginario + "i";
        return real + " - " + (-imaginario) + "i";
    }
}