package personajes.heroes;

import armamento.*;
import personajes.Hero;

public class Arrancar extends Hero {
    public Arrancar(String nombre) {
        super(nombre, 140, 16, new Espada("Cimitarra hueca", 12, 0));
    }

    @Override
    public boolean puedeUsar(Arma arma) {
        // Espadas normales y dagas, pero NO la katana (es exclusiva del Segador)
        return (arma instanceof Espada && !(arma instanceof Katana)) || arma instanceof Daga;
    }

    @Override
    public String getTipo() { 
        return "Arrancar"; 
    }
}