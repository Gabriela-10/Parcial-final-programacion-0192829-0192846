package armamento.equipo;

import java.io.Serializable;

public class Armadura implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nombre;
    private final int defensa;   // daño que reduce cada golpe
    private final int precio;

    public Armadura(String nombre, int defensa, int precio) {
        this.nombre = nombre;
        this.defensa = defensa;
        this.precio = precio;
    }

    public int reducirDanio(int danio) {
        return Math.max(1, danio - defensa);   // siempre entra al menos 1
    }

    public String getNombre() { return nombre; }
    public int getDefensa() { return defensa; }
    public int getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Armadura " + nombre + " [Defensa: " + defensa + ", Precio: " + precio + "]";
    }
}
