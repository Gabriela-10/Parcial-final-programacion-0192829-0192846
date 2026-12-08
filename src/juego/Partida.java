package juego;

import mundos.Nivel;
import personajes.Hero;
import personajes.Villano;
import java.io.Serializable;

public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Hero heroe;
    private Nivel nivel;
    private int indice;   // 0..n-1 = villanos del nivel, n = boss (si el nivel tiene)

    public Partida(Hero heroe) {
        this.heroe = heroe;
        this.nivel = Nivel.crear(1);
        this.indice = 0;
    }

    public Villano enemigoActual() {
        return indice < nivel.getEnemigos().size()
                ? nivel.getEnemigos().get(indice)
                : nivel.getBoss();
    }

    // Devuelve false si ya no hay más niveles (juego terminado)
    public boolean avanzar() {
        indice++;
        int totalPeleas = nivel.getEnemigos().size() + (nivel.tieneBoss() ? 1 : 0);
        if (indice >= totalPeleas) {   // ya terminó todas las peleas del nivel
            if (nivel.getNumero() == Nivel.TOTAL) return false;
            nivel = Nivel.crear(nivel.getNumero() + 1);
            indice = 0;
        }
        return true;
    }

    // true cuando toca pelear contra el boss
    public boolean esBatallaFinal() {
        return nivel.tieneBoss() && indice >= nivel.getEnemigos().size();
    }

    public Hero getHeroe() { return heroe; }
    public Nivel getNivel() { return nivel; }
}