public class CajaDeRegistradora {
    public static void main(String[] args) {
        CajaRegistradora caja = new CajaRegistradora();
        caja.agregarProducto("Pan", 2500);
        caja.agregarProducto("Leche", 4500);
        caja.agregarProducto("Huevos", 8000);
        System.out.println(caja);
        System.out.println("Cambio de 20000: " + caja.calcularCambio(20000));
        caja.cerrarVenta();
        System.out.println("Después de cerrar: " + caja);
    }
}
class CajaRegistradora {
    private double total;
    private int cantidadProductos;
    public CajaRegistradora() { total = 0; cantidadProductos = 0; }
    public void agregarProducto(String nombre, double precio) {
        if (precio <= 0) { System.out.println("Precio inválido"); return; }
        total += precio; cantidadProductos++;
        System.out.println("Agregado: " + nombre + " - $" + precio);
    }
    public double calcularCambio(double pago) {
        if (pago < total) { System.out.println("Pago insuficiente"); return -1; }
        return pago - total;
    }
    public void cerrarVenta() { total = 0; cantidadProductos = 0; }
    public double getTotal() { return total; }
    public String toString() { return "Productos: " + cantidadProductos + " | Total: $" + total; }
}