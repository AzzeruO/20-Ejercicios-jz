public class CafeteriaM {
    public static void main(String[] args) {
        Pedido p = new Pedido("Ana");
        p.agregarItem("Café", 4500);
        p.agregarItem("Pan", 3000);
        p.agregarItem("Jugo", 6000);
        System.out.println(p);
        System.out.println("Total con descuento 10%: " + p.totalConDescuento(10));
    }
}
class Pedido {
    private String cliente;
    private double total;
    private int cantidad;
    public Pedido(String cliente) { this.cliente = cliente; total = 0; cantidad = 0; }
    public void agregarItem(String nombre, double precio) {
        if (precio <= 0) { System.out.println("Precio inválido"); return; }
        total += precio; cantidad++;
        System.out.println("Agregado: " + nombre + " - $" + precio);
    }
    public double totalConDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) return total;
        return total - (total * porcentaje / 100);
    }
    public String toString() { return "Cliente: " + cliente + " | Items: " + cantidad + " | Total: $" + total; }
}