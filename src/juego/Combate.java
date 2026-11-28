package juego;

import personajes.Hero;
import personajes.Villano;

public class Combate {
    public enum Resultado { VICTORIA, DERROTA, SALIR }

    private final Entrada entrada;
    private final MenuPausa pausa;

    public Combate(Entrada entrada, MenuPausa pausa) {
        this.entrada = entrada;
        this.pausa = pausa;
    }

    public Resultado pelear(Partida partida) {
        Hero heroe = partida.getHeroe();
        Villano enemigo = partida.enemigoActual();
        System.out.println("\n--- " + heroe.getNombre() + " vs " + enemigo.getNombre() + " ---");

        while (heroe.estaVivo() && enemigo.estaVivo()) {
            boolean turnoGastado = false;
            while (!turnoGastado) {
                mostrarEstado(heroe, enemigo);
                boolean habilidad = heroe.getArma().puedeActivarHabilidad();

                System.out.println("1. Atacar");
                System.out.println(habilidad ? "2. ¡Activar habilidad del arma!" : "2. (habilidad no disponible)");
                System.out.println("3. Pausa");

                switch (entrada.leerInt(1, 3)) {
                    case 1 -> {
                        int d = heroe.atacar(enemigo);
                        System.out.println(heroe.getNombre() + " golpea: " + d + " de daño");
                        heroe.pasarTurno();
                        turnoGastado = true;
                    }
                    case 2 -> System.out.println(heroe.getArma().activarHabilidad()
                            ? "¡Habilidad activada!" : "Todavía no puedes usarla.");
                    case 3 -> { if (pausa.abrir(partida)) return Resultado.SALIR; }
                }
            }
            if (!enemigo.estaVivo()) break;

            System.out.println(enemigo.actuar(heroe));
            enemigo.pasarTurno();
        }
        return heroe.estaVivo() ? Resultado.VICTORIA : Resultado.DERROTA;
    }

    private void mostrarEstado(Hero h, Villano e) {
        System.out.println("\n" + h.getNombre() + ": " + h.getVida() + "/" + h.getVidaMaxima()
                + "   |   " + e.getNombre() + ": " + e.getVida() + "/" + e.getVidaMaxima());
    }
}