public class CllentadorDeAgua {
    public static void main(String[] args) {
        CalentadorAgua c = new CalentadorAgua(30);
        c.encender();
        c.subirTemperatura(10);
        System.out.println(c);
        c.subirTemperatura(100);
        c.apagar();
        System.out.println(c);
    }
}
class CalentadorAgua {
    private int temperatura;
    private boolean encendido;
    private final int MIN = 20;
    private final int MAX = 80;
    public CalentadorAgua(int temperatura) {
        this.temperatura = (temperatura < MIN || temperatura > MAX) ? MIN : temperatura;
        encendido = false;
    }
    public void encender() { encendido = true; System.out.println("Calentador encendido"); }
    public void apagar() { encendido = false; System.out.println("Calentador apagado"); }
    public void subirTemperatura(int grados) {
        if (!encendido) { System.out.println("Está apagado"); return; }
        temperatura += grados;
        if (temperatura > MAX) { temperatura = MAX; System.out.println("Llegó al máximo: " + MAX); }
    }
    public void bajarTemperatura(int grados) {
        if (!encendido) return;
        temperatura -= grados;
        if (temperatura < MIN) temperatura = MIN;
    }
    public String toString() { return "Encendido: " + encendido + " | Temperatura: " + temperatura + "°C"; }
}