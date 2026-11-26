package personajes.heroes;

import armamento.*;
import personajes.Hero;

public class Segador extends Hero {
    public Segador(String nombre) {
        super(nombre, 120, 18,
              new Katana("Zangetsu", 15, 0, "Tensa Zangetsu", 2.5, 3));
    }

    @Override
    public boolean puedeUsar(Arma arma) {
        return arma instanceof Espada || arma instanceof Daga;   // Katana cuenta como Espada
    }

    @Override
    public String getTipo() { 
        return "Segador"; 
    }
}