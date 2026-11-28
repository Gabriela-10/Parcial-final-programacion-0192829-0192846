package armamento;

import java.io.Serializable;

public abstract class Arma implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nombre;
    private final int danioBase;
    private final int precio;   // en presión espiritual (0 = arma inicial)

    public Arma(String nombre, int danioBase, int precio) {
        this.nombre = nombre;
        this.danioBase = danioBase;
        this.precio = precio;
    }

    // Cada arma define cómo calcula su daño
    public abstract int calcularDanio(int ataqueUsuario);

    public abstract String getTipo();

    // ===== Ganchos para habilidades especiales =====
    // Por defecto las armas no tienen habilidad. Las que sí, las sobrescriben.
    public boolean tieneHabilidad() { 
        return false;
    }
    public boolean puedeActivarHabilidad() { 
        return false; 
    }
    public boolean activarHabilidad() { 
        return false; 
    }

    // Se llama al final de cada turno del portador
    public void pasarTurno() { 
    }

    public String getNombre() { 
        return nombre; 
    }
    public int getDanioBase() { 
        return danioBase; 
    }
    public int getPrecio() { 
        return precio; 
    }

    @Override
    public String toString() {
        return getTipo() + " " + nombre + " [Daño base: " + danioBase + ", Precio: " + precio + "]";
    }
}