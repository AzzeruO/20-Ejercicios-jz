public class MainReloj {
    public static void main(String[] args) {
        Reloj r = new Reloj(23, 59, 58);
        for (int i = 0; i < 5; i++) {
            r.avanzarSegundo();
            System.out.println(r);
        }
        Reloj r2 = new Reloj(25, 70, 70);
        System.out.println(r2);
    }
}
class Reloj {
    private int hora, minuto, segundo;
    public Reloj(int hora, int minuto, int segundo) {
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59) {
            System.out.println("Hora inválida, se asigna 00:00:00");
            this.hora = 0; this.minuto = 0; this.segundo = 0;
        } else {
            this.hora = hora; this.minuto = minuto; this.segundo = segundo;
        }
    }
    public void avanzarSegundo() {
        segundo++;
        if (segundo == 60) { segundo = 0; minuto++; }
        if (minuto == 60) { minuto = 0; hora++; }
        if (hora == 24) { hora = 0; }
    }
    public String toString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}