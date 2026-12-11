import java.util.ArrayList;
public class CronometroM {
    public static void main(String[] args) throws Exception {
        Cronometro cr = new Cronometro();
        cr.iniciar();
        Thread.sleep(100);
        cr.marcarLap();
        Thread.sleep(100);
        cr.marcarLap();
        cr.detener();
        System.out.println(cr);
    }
}
class Cronometro {
    private long inicio, fin;
    private boolean corriendo;
    private ArrayList<Long> laps;
    public Cronometro() { laps = new ArrayList<>(); corriendo = false; }
    public void iniciar() {
        if (corriendo) { System.out.println("Ya está corriendo"); return; }
        inicio = System.currentTimeMillis(); corriendo = true; laps.clear();
    }
    public void marcarLap() {
        if (!corriendo) { System.out.println("Cronómetro no iniciado"); return; }
        laps.add(System.currentTimeMillis() - inicio);
        System.out.println("Lap " + laps.size() + ": " + laps.get(laps.size() - 1) + " ms");
    }
    public void detener() { if (!corriendo) return; fin = System.currentTimeMillis(); corriendo = false; }
    public void reiniciar() { corriendo = false; laps.clear(); inicio = 0; fin = 0; }
    public long getTiempoTotal() { return corriendo ? System.currentTimeMillis() - inicio : fin - inicio; }
    public String toString() { return "Tiempo total: " + getTiempoTotal() + " ms | Laps: " + laps.size(); }
}