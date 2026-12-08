package mundos;

import personajes.*;
import personajes.bosses.*;
import personajes.villanos.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.Serializable;

public class Nivel implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int TOTAL = 3;   // 2 niveles con Vizard + la batalla final con el boss

    private final int numero;
    private final String nombre;
    private final List<Villano> enemigos = new ArrayList<>();
    private final Boss boss;   // null = este nivel no tiene boss

    // Los enemigos se pelean en el orden en que los pongas; el boss (si hay) va al final
    private Nivel(int numero, String nombre, Boss boss, Villano... enemigos) {
        this.numero = numero;
        this.nombre = nombre;
        this.boss = boss;
        this.enemigos.addAll(Arrays.asList(enemigos));
    }

    public static Nivel crear(int numero) {
        return switch (numero) {
            case 1 -> new Nivel(1, "Bosque de los Vizards", null,
                    new Vizard());
            case 2 -> new Nivel(2, "Calles de Karakura", null,
                    new Vizard());
            // Batalla final: solo el boss, sin enemigos antes
            case 3 -> new Nivel(3, "Dimensión Oscura", new Gokumonkyo());
            default -> throw new IllegalArgumentException("Nivel inexistente: " + numero);
        };
    }

    public boolean tieneBoss() { return boss != null; }

    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public List<Villano> getEnemigos() { return enemigos; }
    public Boss getBoss() { return boss; }
}