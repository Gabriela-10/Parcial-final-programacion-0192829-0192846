package personajes;

import armamento.Arma;
import armamento.equipo.Armadura;
import armamento.equipo.Escudo;
import java.io.Serializable;

public abstract class Personaje implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int vida;
    private int vidaMaxima;
    private int ataque;

    private Arma arma;
    private Armadura armadura;
    private Escudo escudo;

    public Personaje(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
    }

    public abstract String getTipo();

    // Cada clase define qué armas puede usar
    public abstract boolean puedeUsar(Arma arma);

    // ===== Combate =====
    // Devuelve el daño que realmente recibió el objetivo (útil para imprimir)
    public int atacar(Personaje objetivo) {
        int danio = (arma != null) ? arma.calcularDanio(ataque) : ataque;
        return objetivo.recibirDanio(danio);
    }

    // Devuelve el daño que realmente recibió el objetivo (útil para imprimir)

    public int recibirDanio(int danio) {
        if (escudo != null && escudo.bloquea()) {
            return 0;   // bloqueó el golpe completo
        }
        if (armadura != null) {
            danio = armadura.reducirDanio(danio);
        }
        vida = Math.max(0, vida - danio);
        return danio;
    }

    public void curar(int cantidad) {
        vida = Math.min(vidaMaxima, vida + cantidad);
    }

    // Daño que ignora armadura y escudo
    public int recibirDanioDirecto(int danio) {
        vida = Math.max(0, vida - danio);
        return danio;
    }

    public boolean estaVivo() { return vida > 0; }

    // Llamar al final de cada turno del personaje
    public void pasarTurno() {
        if (arma != null) arma.pasarTurno();
    }

    // ===== Equipo =====
    public boolean equipar(Arma arma) {
        if (puedeUsar(arma)) {
            this.arma = arma;
            return true;
        }
        return false;
    }

    public void equiparArmadura(Armadura armadura) { 
        this.armadura = armadura; 
    }
    
    public void equiparEscudo(Escudo escudo) { 
        this.escudo = escudo; 
    }

    // ===== Getters =====
    public String getNombre() { 
        return nombre; 
    }

    public int getVida() { 
        return vida; 
    }

    public int getAtaque() { 
        return ataque; 
    }

    public void setAtaque(int ataque) { 
        this.ataque = ataque; 
    }

    public Arma getArma() { 
        return arma; 
    }

    public Armadura getArmadura() { 
        return armadura; 
    }

    public Escudo getEscudo() { 
        return escudo; 
    }

    public int getVidaMaxima() { 
        return vidaMaxima; 
    }

    public void aumentarVidaMaxima(int extra) {
        vidaMaxima += extra;
        vida += extra;
    }

    @Override
    public String toString() {
        return getTipo() + " " + nombre + " [Vida: " + vida + "/" + vidaMaxima
                + ", Ataque: " + ataque + ", Arma: " + (arma != null ? arma.getNombre() : "ninguna") + "]";
    }
}