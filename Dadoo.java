import java.util.Random;
public class Dadoo {
    public static void main(String[] args) {
        Dado dado6 = new Dado(6);
        Dado dado20 = new Dado(20);
        Dado dadoInvalido = new Dado(1);
        System.out.println("=== LANZAMIENTOS ===");
        for (int i = 1; i <= 5; i++) System.out.println("Lanzamiento " + i + ": " + dado6.lanzar());
        dado20.lanzar();
        System.out.println(dado6);
        System.out.println(dado20);    
        System.out.println(dadoInvalido);
        if (dado6.esMayorQue(dado20)) System.out.println("El dado de 6 sacó más que el de 20");
        else System.out.println("El dado de 20 sacó igual o más que el de 6");
    }
}
class Dado {
    private int numeroCaras;
    private int caraActual;
    private Random random;
    public Dado(int numeroCaras) {
        if (numeroCaras < 2) { System.out.println("Número de caras inválido, se asigna 6 por defecto."); this.numeroCaras = 6; }
        else this.numeroCaras = numeroCaras;
        this.caraActual = 1; this.random = new Random();
    }
    public Dado() { this(6); }
    public int lanzar() { caraActual = random.nextInt(numeroCaras) + 1; return caraActual; }
    public boolean esMayorQue(Dado otro) { return this.caraActual > otro.getCaraActual(); }
    public int getNumeroCaras() { return numeroCaras; }
    public int getCaraActual() { return caraActual; }
    public void setNumeroCaras(int numeroCaras) {
        if (numeroCaras < 2) { System.out.println("Número de caras inválido."); return; }
        this.numeroCaras = numeroCaras; this.caraActual = 1;
    }
    @Override
    public String toString() { return "Dado de " + numeroCaras + " caras | Cara actual: " + caraActual; }
}