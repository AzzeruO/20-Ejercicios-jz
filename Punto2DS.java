public class Punto2DS {
    public static void main(String[] args) {
        Punto2D p1 = new Punto2D(0, 0);
        Punto2D p2 = new Punto2D(3, 4);
        System.out.println("Distancia: " + p1.distanciaA(p2));
        p1.mover(1, 1);
        System.out.println(p1);
    }
}
class Punto2D {
    private double x, y;
    public Punto2D(double x, double y) { this.x = x; this.y = y; }
    public Punto2D() { this(0, 0); }
    public double getX() { return x; }
    public double getY() { return y; }
    public void mover(double dx, double dy) { x += dx; y += dy; }
    public double distanciaA(Punto2D otro) {
        double dx = x - otro.x, dy = y - otro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    public String toString() { return "(" + x + ", " + y + ")"; }
}