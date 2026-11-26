package personajes.villanos;

import armamento.*;
import personajes.Villano;

public class HollowPequeno extends Villano {
    public HollowPequeno() {
        super("Hollow Pequeño", 50, 10, 20, 15, new Daga("Garra", 5, 0));
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Daga; }

    @Override
    public String getTipo() { 
        return "Hollow"; 
    }
}