public class MainEstudiante {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("2024001", "Ana López", "Ing. Sistemas");
        e1.asignarNota(0, 4.5);
        e1.asignarNota(1, 4.0);
        e1.asignarNota(2, 5.0);
        e1.asignarNota(3, 3.8);
        e1.asignarNota(1, 7.0);
        Estudiante e2 = new Estudiante("2024002", "Carlos Ruiz", "Ing. Sistemas", new double[]{2.5, 3.0, 2.8, 3.2});
        Estudiante e3 = new Estudiante("2024003", "María Díaz", "Contaduría");
        e3.asignarNota(0, 5.0);
        e3.asignarNota(1, 4.8);
        System.out.println("=== BOLETÍN ACADÉMICO ===");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
    }
}
class Estudiante {
    private String codigo;
    private String nombre;
    private String carrera;
    private double[] notas;
    public Estudiante(String codigo, String nombre, String carrera) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.carrera = carrera;
        this.notas = new double[4];
        for (int i = 0; i < notas.length; i++) notas[i] = -1;
    }
    public Estudiante(String codigo, String nombre, String carrera, double[] notasIniciales) {
        this(codigo, nombre, carrera);
        if (notasIniciales != null) {
            for (int i = 0; i < notasIniciales.length && i < 4; i++) asignarNota(i, notasIniciales[i]);
        }
    }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public void asignarNota(int posicion, double nota) {
        if (posicion < 0 || posicion >= 4) { System.out.println("Posición inválida: " + posicion); return; }
        if (nota < 0.0 || nota > 5.0) { System.out.println("Nota fuera de rango (0.0 - 5.0), no se cambia: " + nota); return; }
        notas[posicion] = nota;
    }
    public double calcularPromedio() {
        double suma = 0; int contador = 0;
        for (double n : notas) { if (n != -1) { suma += n; contador++; } }
        if (contador == 0) return 0;
        return suma / contador;
    }
    public String obtenerEstado() {
        double promedio = calcularPromedio();
        if (promedio >= 4.5) return "Promoción";
        if (promedio >= 3.0) return "Aprobado";
        return "Deficiente";
    }
    @Override
    public String toString() {
        return "Código: " + codigo + " | Nombre: " + nombre + " | Carrera: " + carrera + " | Promedio: " + String.format("%.2f", calcularPromedio()) + " | Estado: " + obtenerEstado();
    }
}