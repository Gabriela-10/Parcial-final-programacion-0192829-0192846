package personajes.bosses;

import armamento.*;
import personajes.*;

public class Sulford extends Boss {
    public Sulford() {
        super("Sulford", 280, 22, 220, 180, new Espada("Hoja ácida", 12, 0), 3);
    }

    @Override
    protected String habilidadEspecial(Personaje objetivo) {
        int danio = objetivo.recibirDanioDirecto((int) (danioNormal() * 1.5));
        return getNombre() + " usa CORTE PERFORANTE (ignora defensa): " + danio + " de daño";
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Espada; }

    @Override
    public String getTipo() { return "Boss"; }
}