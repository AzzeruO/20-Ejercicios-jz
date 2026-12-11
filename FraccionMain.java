public class FraccionMain {
    public static void main(String[] args) {
        Fraccion f1 = new Fraccion(1, 2);
        Fraccion f2 = new Fraccion(3, 4);
        System.out.println("Suma: " + f1.sumar(f2));
        System.out.println("Resta: " + f1.restar(f2));
        System.out.println("Multiplicación: " + f1.multiplicar(f2));
        System.out.println("División: " + f1.dividir(f2));
    }
}
class Fraccion {
    private int numerador;
    private int denominador;
    public Fraccion(int numerador, int denominador) {
        if (denominador == 0) { System.out.println("Denominador no puede ser 0, se pone 1"); denominador = 1; }
        this.numerador = numerador; this.denominador = denominador;
        simplificar();
    }
    public Fraccion(int entero) { this(entero, 1); }
    private int mcd(int a, int b) { return b == 0 ? a : mcd(b, a % b); }
    private void simplificar() {
        int d = mcd(Math.abs(numerador), Math.abs(denominador));
        numerador /= d; denominador /= d;
        if (denominador < 0) { denominador = -denominador; numerador = -numerador; }
    }
    public Fraccion sumar(Fraccion o) { return new Fraccion(numerador * o.denominador + o.numerador * denominador, denominador * o.denominador); }
    public Fraccion restar(Fraccion o) { return new Fraccion(numerador * o.denominador - o.numerador * denominador, denominador * o.denominador); }
    public Fraccion multiplicar(Fraccion o) { return new Fraccion(numerador * o.numerador, denominador * o.denominador); }
    public Fraccion dividir(Fraccion o) {
        if (o.numerador == 0) { System.out.println("No se puede dividir por cero"); return new Fraccion(0, 1); }
        return new Fraccion(numerador * o.denominador, denominador * o.numerador);
    }
    public String toString() { return numerador + "/" + denominador; }
}