package armamento.equipo;

import java.util.Random;

public class Escudo {
    private final String nombre;
    private final double probBloqueo;   // 0.0 a 1.0
    private final int precio;
    private final Random random = new Random();

    public Escudo(String nombre, double probBloqueo, int precio) {
        this.nombre = nombre;
        this.probBloqueo = probBloqueo;
        this.precio = precio;
    }

    // Devuelve true si bloquea el golpe completo
    public boolean bloquea() {
        return random.nextDouble() < probBloqueo;
    }

    public String getNombre() { return nombre; }
    public double getProbBloqueo() { return probBloqueo; }
    public int getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Escudo " + nombre + " [Bloqueo: " + (int) (probBloqueo * 100) + "%, Precio: " + precio + "]";
    }
}