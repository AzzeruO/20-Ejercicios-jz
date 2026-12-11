import java.util.ArrayList;
public class MusicR {
    public static void main(String[] args) {
        Reproductor r = new Reproductor();
        r.agregarCancion("Blinding Lights");
        r.agregarCancion("Flowers");
        r.agregarCancion("As It Was");
        r.reproducir();
        r.siguiente();
        r.siguiente();
        r.pausar();
        System.out.println(r);
    }
}
class Reproductor {
    private ArrayList<String> lista;
    private int indiceActual;
    private boolean reproduciendo;
    public Reproductor() { lista = new ArrayList<>(); indiceActual = 0; reproduciendo = false; }
    public void agregarCancion(String cancion) { if (cancion == null || cancion.isEmpty()) return; lista.add(cancion); }
    public void reproducir() {
        if (lista.isEmpty()) { System.out.println("Lista vacía"); return; }
        reproduciendo = true; System.out.println("Reproduciendo: " + lista.get(indiceActual));
    }
    public void pausar() { reproduciendo = false; System.out.println("Pausado"); }
    public void siguiente() { if (lista.isEmpty()) return; indiceActual = (indiceActual + 1) % lista.size(); reproducir(); }
    public void anterior() { if (lista.isEmpty()) return; indiceActual = (indiceActual - 1 + lista.size()) % lista.size(); reproducir(); }
    public String toString() { return "Canción actual: " + (lista.isEmpty() ? "Ninguna" : lista.get(indiceActual)) + " | Reproduciendo: " + reproduciendo; }
}