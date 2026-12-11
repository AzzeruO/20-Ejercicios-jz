public class MainContador {
    public static void main(String[] args) {
        Contador c1 = new Contador();
        Contador c2 = new Contador();
        c1.incrementar(); c1.incrementar();
        c2.incrementar();
        System.out.println("c1: " + c1.getValor() + " | c2: " + c2.getValor());
        System.out.println("Total global (static): " + Contador.getTotalGlobal());
        System.out.println("Instancias creadas: " + Contador.getCantidadInstancias());
    }
}
class Contador {
    private int valor;
    private static int totalGlobal = 0;
    private static int cantidadInstancias = 0;
    public Contador() { cantidadInstancias++; }
    public void incrementar() { valor++; totalGlobal++; }
    public void decrementar() { valor--; totalGlobal--; }
    public int getValor() { return valor; }
    public static int getTotalGlobal() { return totalGlobal; }
    public static int getCantidadInstancias() { return cantidadInstancias; }
}