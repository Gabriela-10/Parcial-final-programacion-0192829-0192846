package mundos;

import personajes.*;
import personajes.bosses.*;
import personajes.villanos.*;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Nivel implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int numero;
    private final String nombre;
    private final List<Villano> enemigos = new ArrayList<>();
    private final Boss boss;

    private Nivel(int numero, String nombre, Boss boss) {
        this.numero = numero;
        this.nombre = nombre;
        this.boss = boss;
        enemigos.add(new HollowPequeno());
        enemigos.add(new HollowGrande());
        enemigos.add(new Vizard());
    }

    public static Nivel crear(int numero) {
        return switch (numero) {
            case 1 -> new Nivel(1, "Bosque Hueco", new Pix());
            case 2 -> new Nivel(2, "Ruinas", new Sulford());
            case 3 -> new Nivel(3, "Valle Espectral", new Liwei());
            case 4 -> new Nivel(4, "Dimensión Oscura", new Gokumonkyo());
            case 5 -> new Nivel(5, "Hueco Mundo", new HollowSupreme());
            default -> throw new IllegalArgumentException("Nivel inexistente: " + numero);
        };
    }

    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public List<Villano> getEnemigos() { return enemigos; }
    public Boss getBoss() { return boss; }
}