public class TarjetaDeCredito{
    
    public static void main(String[] args) {
        TarjetaCredito t = new TarjetaCredito("Ana López", 2000000, 500000);
        t.comprar(300000);
        t.comprar(3000000);
        t.pagar(200000);
        System.out.println(t);
    }
}
class TarjetaCredito {
    private String titular;
    private double cupoTotal;
    private double saldoUsado;
    public TarjetaCredito(String titular, double cupoTotal, double saldoUsado) {
        if (cupoTotal <= 0) cupoTotal = 1000000;
        this.titular = titular; this.cupoTotal = cupoTotal;
        this.saldoUsado = (saldoUsado < 0 || saldoUsado > cupoTotal) ? 0 : saldoUsado;
    }
    public boolean comprar(double valor) {
        if (valor <= 0) { System.out.println("Compra inválida"); return false; }
        if (saldoUsado + valor > cupoTotal) { System.out.println("Cupo insuficiente, compra rechazada: " + valor); return false; }
        saldoUsado += valor; System.out.println("Compra aprobada: " + valor); return true;
    }
    public void pagar(double valor) {
        if (valor <= 0) { System.out.println("Pago inválido"); return; }
        saldoUsado -= valor; if (saldoUsado < 0) saldoUsado = 0;
    }
    public double cupoDisponible() { return cupoTotal - saldoUsado; }
    public String toString() { return titular + " | Cupo: $" + cupoTotal + " | Usado: $" + saldoUsado + " | Disponible: $" + cupoDisponible(); }
}