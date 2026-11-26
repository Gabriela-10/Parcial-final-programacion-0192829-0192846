package personajes.heroes;

import armamento.*;
import personajes.Hero;

public class Humano extends Hero {
    public Humano(String nombre) {
        super(nombre, 100, 14, new Daga("Daga de hierro", 8, 0));
    }

    @Override
    public boolean puedeUsar(Arma arma) {
        return arma instanceof Daga || arma instanceof Espada || arma instanceof Arco;
    }

    @Override
    public String getTipo() { 
        return "Humano"; 
    }
}