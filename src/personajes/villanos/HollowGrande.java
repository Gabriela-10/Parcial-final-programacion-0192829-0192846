package personajes.villanos;

import armamento.*;
import personajes.Villano;

public class HollowGrande extends Villano {
    public HollowGrande() {
        super("Hollow Grande", 110, 16, 45, 35, new Espada("Garra colosal", 10, 0));
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Espada || arma instanceof Daga; }

    @Override
    public String getTipo() { 
        return "Hollow"; 
    }
}