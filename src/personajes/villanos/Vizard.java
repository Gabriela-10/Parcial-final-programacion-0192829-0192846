package personajes.villanos;

import armamento.*;
import personajes.Personaje;
import personajes.Villano;

public class Vizard extends Villano {
    private boolean mascaraPuesta = false;

    public Vizard() {
        super("Vizard", 70, 16, 60, 50, new Espada("Zanpakuto rota", 10, 0));
    }

    @Override
    public String actuar(Personaje objetivo) {
        String aviso = "";
        if (!mascaraPuesta && getVida() < getVidaMaxima() / 2) {
            mascaraPuesta = true;
            setAtaque(getAtaque() + 8);
            aviso = getNombre() + " se pone la máscara y su ataque aumenta. ";
        }
        return aviso + super.actuar(objetivo);
    }

    @Override
    public boolean puedeUsar(Arma arma) { return arma instanceof Espada || arma instanceof Espada; }

    @Override
    public String getTipo() { return "Vizard"; }
}