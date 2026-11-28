package personajes.bosses;

import armamento.*;
import personajes.*;

public class HollowSupreme extends Boss {
    public HollowSupreme() {
        super("Hollow Supremo", 600, 35, 600, 500, new Espada("Garra suprema", 18, 0), 4);
    }

    @Override
    protected String habilidadEspecial(Personaje objetivo) {
        int danio = objetivo.recibirDanioDirecto(60);
        return getNombre() + " dispara CERO SUPREMO: " + danio + " de daño directo";
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Espada; }

    @Override
    public String getTipo() { return "Boss"; }
}