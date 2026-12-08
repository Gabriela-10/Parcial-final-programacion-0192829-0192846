package personajes.heroes;

import armamento.*;
import personajes.Hero;

public class Quincy extends Hero {
    public Quincy(String nombre, Arma armaInicial) {
        super(nombre, 90, 22, armaInicial);
    }

    // Katana extiende Espada, así que "instanceof Espada" también la incluye
    @Override
    public boolean puedeUsar(Arma arma) {
        return arma instanceof Arco || arma instanceof Espada;
    }

    @Override
    public String getTipo() {
        return "Quincy";
    }
}