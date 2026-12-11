public class SemaforoMain {
    public static void main(String[] args) {
        Semaforo s = new Semaforo();
        for (int i = 0; i < 5; i++) { System.out.println(s); s.cambiar(); }
        s.setColor("Azul");
    }
}
class Semaforo {
    private String color;
    public Semaforo() { color = "Rojo"; }
    public Semaforo(String color) { setColor(color); }
    public String getColor() { return color; }
    public void setColor(String color) {
        if (!color.equals("Rojo") && !color.equals("Amarillo") && !color.equals("Verde")) { System.out.println("Color inválido: " + color); return; }
        this.color = color;
    }
    public void cambiar() {
        if (color.equals("Rojo")) color = "Verde";
        else if (color.equals("Verde")) color = "Amarillo";
        else color = "Rojo";
    }
    public boolean puedeAvanzar() { return color.equals("Verde"); }
    public String toString() { return "Semáforo: " + color + " | ¿Puede avanzar? " + puedeAvanzar(); }
}