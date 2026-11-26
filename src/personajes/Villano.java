package personajes;

import armamento.Arma;

public abstract class Villano extends Personaje {
    private final int recompensaXp;
    private final int recompensaPresion;

    public Villano(String nombre, int vida, int ataque,
                   int recompensaXp, int recompensaPresion, Arma armaInicial) {
        super(nombre, vida, ataque);
        this.recompensaXp = recompensaXp;
        this.recompensaPresion = recompensaPresion;
        if (armaInicial != null) super.equipar(armaInicial);
    }

    // Lo que hace el villano en su turno. Devuelve un texto para mostrar.
    public String actuar(Personaje objetivo) {
        int danio = atacar(objetivo);
        return getNombre() + " ataca a " + objetivo.getNombre() + ": " + danio + " de daño";
    }

    public int getRecompensaXp() { return recompensaXp; }
    public int getRecompensaPresion() { return recompensaPresion; }
}