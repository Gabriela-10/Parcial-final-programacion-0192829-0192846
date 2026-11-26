package personajes.bosses;

import armamento.*;
import personajes.*;

public class Pix extends Boss {
    public Pix() {
        super("Pix", 200, 18, 150, 120, new Daga("Colmillos gemelos", 8, 0), 3);
    }

    @Override
    protected String habilidadEspecial(Personaje objetivo) {
        int total = atacar(objetivo) + atacar(objetivo);
        return getNombre() + " usa RÁFAGA GEMELA: " + total + " de daño";
    }

    @Override
    public boolean puedeUsar(Arma arma) { 
        return arma instanceof Daga; 
    }

    @Override
    public String getTipo() { 
        return "Boss"; 
    }
}