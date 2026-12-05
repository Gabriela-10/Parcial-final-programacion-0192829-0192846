package personajes.heroes;

import armamento.*;
import personajes.Hero;

public class Quincy extends Hero {
    public Quincy(String nombre) {
        super(nombre, 90, 22, new Arco("Arco Reishi", 12, 0));
    }

    @Override
    public boolean puedeUsar(Arma arma) {
        return arma instanceof Arco || arma instanceof Arco;
    }

    @Override
    public String getTipo() { 
        return "Quincy"; 
    }
}