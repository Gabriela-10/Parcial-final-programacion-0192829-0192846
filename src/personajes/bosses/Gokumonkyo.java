package personajes.bosses;

import armamento.*;
import personajes.*;

public class Gokumonkyo extends Boss {
    public Gokumonkyo() {
        super("Gokumonkyo", 140, 18, 400, 350, new Arco("Daga sombría", 12, 0), 4);
    }

    @Override
    protected String habilidadEspecial(Personaje objetivo) {
        int danio = objetivo.recibirDanio((int) (danioNormal() * 1.5));
        objetivo.setAtaque(Math.max(1, objetivo.getAtaque() - 2));
        return getNombre() + " usa MALDICIÓN OSCURA: " + danio
                + " de daño y reduce el ataque de " + objetivo.getNombre();
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Arco; }

    @Override
    public String getTipo() { return "Boss"; }
}