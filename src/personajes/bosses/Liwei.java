package personajes.bosses;

import armamento.*;
import personajes.*;

public class Liwei extends Boss {
    public Liwei() {
        super("Liwei", 350, 26, 300, 250, new Arco("Arco espectral", 14, 0), 3);
    }

    @Override
    protected String habilidadEspecial(Personaje objetivo) {
        int danio = objetivo.recibirDanio(danioNormal());
        curar(danio / 2);
        return getNombre() + " usa FLECHA VAMPÍRICA: " + danio + " de daño y se cura " + (danio / 2);
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Arco; }

    @Override
    public String getTipo() { return "Boss"; }
}