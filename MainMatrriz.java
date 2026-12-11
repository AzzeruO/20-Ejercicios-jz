public class MainMatrriz {
    public static void main(String[] args) {
        Matriz2D m1 = new Matriz2D(1, 2, 3, 4);
        Matriz2D m2 = new Matriz2D(5, 6, 7, 8);
        System.out.println("M1: " + m1);
        System.out.println("M2: " + m2);
        System.out.println("Suma: " + m1.sumar(m2));
        System.out.println("Multiplicación: " + m1.multiplicar(m2));
        System.out.println("Determinante M1: " + m1.determinante());
    }
}
class Matriz2D {
    private double a, b, c, d;
    public Matriz2D(double a, double b, double c, double d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public Matriz2D sumar(Matriz2D o) { return new Matriz2D(a + o.a, b + o.b, c + o.c, d + o.d); }
    public Matriz2D multiplicar(Matriz2D o) { return new Matriz2D(a * o.a + b * o.c, a * o.b + b * o.d, c * o.a + d * o.c, c * o.b + d * o.d); }
    public double determinante() { return a * d - b * c; }
    public String toString() { return "[" + a + ", " + b + " | " + c + ", " + d + "]"; }
}