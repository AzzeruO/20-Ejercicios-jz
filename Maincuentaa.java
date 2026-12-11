public class Maincuentaa {
    public static void main(String[] args) {
        CuentaAhorroSimple c = new CuentaAhorroSimple("Ana", 100000, 0.02);
        System.out.println("Saldo en 12 meses: " + c.simularMeses(12));
        System.out.println("Saldo en 24 meses: " + c.simularMeses(24));
        System.out.println("Saldo en 36 meses: " + c.simularMeses(36));
        c.aplicarInteresMensual();
        System.out.println(c);
    }
}
class CuentaAhorroSimple {
    private String titular;
    private double saldoActual;
    private double tasaInteresMensual;
    public CuentaAhorroSimple(String titular, double saldoActual, double tasaInteresMensual) {
        if (saldoActual <= 0) { System.out.println("Saldo inicial debe ser positivo"); saldoActual = 0; }
        if (tasaInteresMensual < 0 || tasaInteresMensual > 1) { System.out.println("Tasa inválida"); tasaInteresMensual = 0; }
        this.titular = titular; this.saldoActual = saldoActual; this.tasaInteresMensual = tasaInteresMensual;
    }
    public void depositar(double valor) {
        if (valor <= 0) { System.out.println("No se permiten valores negativos"); return; }
        saldoActual += valor;
    }
    public void retirar(double valor) {
        if (valor <= 0 || valor > saldoActual) { System.out.println("Retiro inválido"); return; }
        saldoActual -= valor;
    }
    public void aplicarInteresMensual() { saldoActual += saldoActual * tasaInteresMensual; }
    public double simularMeses(int numeroMeses) {
        if (numeroMeses <= 0) return saldoActual;
        double futuro = saldoActual;
        for (int i = 0; i < numeroMeses; i++) futuro += futuro * tasaInteresMensual;
        return futuro;
    }
    public String toString() { return titular + " | Saldo: " + saldoActual; }
}