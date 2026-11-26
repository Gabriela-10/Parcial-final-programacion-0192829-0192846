package personajes;

import armamento.Arma;

public abstract class Boss extends Villano {
    private final int cooldownMax;
    private int cooldownActual;

    public Boss(String nombre, int vida, int ataque, int recompensaXp,
                int recompensaPresion, Arma armaInicial, int cooldownMax) {
        super(nombre, vida, ataque, recompensaXp, recompensaPresion, armaInicial);
        this.cooldownMax = cooldownMax;
        this.cooldownActual = cooldownMax;   // no usa la habilidad en el primer turno
    }

    // Cada boss define su habilidad. Devuelve el texto de lo que pasó.
    protected abstract String habilidadEspecial(Personaje objetivo);

    @Override
    public String actuar(Personaje objetivo) {
        if (cooldownActual <= 0) {
            cooldownActual = cooldownMax;
            return habilidadEspecial(objetivo);
        }
        return super.actuar(objetivo);
    }

    @Override
    public void pasarTurno() {
        super.pasarTurno();
        if (cooldownActual > 0) cooldownActual--;
    }

    // Daño de un ataque normal, sin aplicarlo todavía
    protected int danioNormal() {
        return (getArma() != null) ? getArma().calcularDanio(getAtaque()) : getAtaque();
    }

    public int getCooldownActual() { 
        return cooldownActual; 
    }
}