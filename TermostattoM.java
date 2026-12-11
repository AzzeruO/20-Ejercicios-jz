public class TermostattoM {
    public static void main(String[] args) {
        Termostato t = new Termostato(25);
        t.setTemperaturaActual(18);
        System.out.println(t);
        System.out.println("¿Necesita calefacción? " + t.necesitaCalefaccion());
        t.setTemperaturaActual(30);
        System.out.println(t);
        System.out.println("¿Necesita ventilación? " + t.necesitaVentilacion());
    }
}
class Termostato {
    private double temperaturaDeseada;
    private double temperaturaActual;
    public Termostato(double temperaturaDeseada) { setTemperaturaDeseada(temperaturaDeseada); }
    public void setTemperaturaDeseada(double t) {
        if (t < 10 || t > 35) { System.out.println("Temperatura deseada fuera de rango 10-35"); return; }
        temperaturaDeseada = t;
    }
    public void setTemperaturaActual(double t) {
        if (t < -10 || t > 50) { System.out.println("Temperatura actual inválida"); return; }
        temperaturaActual = t;
    }
    public boolean necesitaCalefaccion() { return temperaturaActual < temperaturaDeseada - 1; }
    public boolean necesitaVentilacion() { return temperaturaActual > temperaturaDeseada + 1; }
    public String toString() { return "Deseada: " + temperaturaDeseada + "°C | Actual: " + temperaturaActual + "°C | Estado: " + (necesitaCalefaccion() ? "CALEFACCIÓN" : necesitaVentilacion() ? "VENTILACIÓN" : "ESTABLE"); }
}