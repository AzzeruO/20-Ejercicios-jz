import java.util.Random;
public class PasswordM{
    
    public static void main(String[] args) {
        GeneradorContrasenas g = new GeneradorContrasenas();
        System.out.println("Pass 8: " + g.generar(8));
        System.out.println("Pass 12 con símbolos: " + g.generar(12, true));
        System.out.println("Pass inválido (3): " + g.generar(3));
    }
}
class GeneradorContrasenas {
    private Random random;
    public GeneradorContrasenas() { random = new Random(); }
    public String generar(int longitud) { return generar(longitud, false); }
    public String generar(int longitud, boolean conSimbolos) {
        if (longitud < 4) { System.out.println("Longitud mínima 4"); return ""; }
        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String simbolos = "!@#$%&*?";
        String caracteres = conSimbolos ? letras + simbolos : letras;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) sb.append(caracteres.charAt(random.nextInt(caracteres.length())));
        return sb.toString();
    }
}