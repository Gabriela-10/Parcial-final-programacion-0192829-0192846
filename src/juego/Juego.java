package juego;

import armamento.Arma;
import personajes.Hero;
import personajes.Villano;
import juego.tienda.Tienda;
import java.util.List;

public class Juego {
    private final Entrada entrada;
    private final MenuPausa pausa;
    private final Combate combate;
    private final Tienda tienda = new Tienda();

    public Juego(Entrada entrada) {
        this.entrada = entrada;
        this.pausa = new MenuPausa(entrada);
        this.combate = new Combate(entrada, pausa);
    }

    public void jugar(Partida partida) {
        Hero heroe = partida.getHeroe();

        while (true) {
            if (partida.esBatallaFinal()) {
                System.out.println("\n=== ¡BATALLA FINAL! — " + partida.getNivel().getNombre() + " ===");
            } else {
                System.out.println("\n=== Nivel " + partida.getNivel().getNumero()
                        + ": " + partida.getNivel().getNombre() + " ===");
            }

            Villano enemigo = partida.enemigoActual();
            Combate.Resultado r = combate.pelear(partida);

            if (r == Combate.Resultado.SALIR) return;
            if (r == Combate.Resultado.DERROTA) {
                System.out.println("\nHas caído... Fin de la partida.");
                return;
            }

            heroe.ganarPresion(enemigo.getRecompensaPresion());
            heroe.ganarExperiencia(enemigo.getRecompensaXp());
            heroe.curar(heroe.getVidaMaxima() / 2);
            System.out.println("\nVictoria. +" + enemigo.getRecompensaPresion() + " presión espiritual.");

            if (!partida.avanzar()) {
                System.out.println("\n¡Has completado el juego!");
                return;
            }

            if (menuEntrePeleas(partida)) return;
        }
    }

    // true = salir al menú principal
    private boolean menuEntrePeleas(Partida partida) {
        Hero heroe = partida.getHeroe();
        while (true) {
            System.out.println("\n===== DESCANSO =====  Vida: " + heroe.getVida() + "/" + heroe.getVidaMaxima()
                    + "  |  Presión: " + heroe.getPresionEspiritual());
            System.out.println("1. Continuar");
            System.out.println("2. Tienda");
            System.out.println("3. Cambiar arma");
            System.out.println("4. Guardar partida");
            System.out.println("5. Salir al menú principal");

            switch (entrada.leerInt(1, 5)) {
                case 1 -> { return false; }
                case 2 -> tienda.abrir(heroe, entrada);
                case 3 -> cambiarArma(heroe);
                case 4 -> pausa.guardar(partida);
                case 5 -> {
                    System.out.println("¿Salir sin guardar? 1. Sí  2. No");
                    if (entrada.leerInt(1, 2) == 1) return true;
                }
            }
        }
    }

    private void cambiarArma(Hero heroe) {
        List<Arma> inv = heroe.getInventario();
        System.out.println("\nArma actual: " + heroe.getArma().getNombre());
        for (int i = 0; i < inv.size(); i++) {
            System.out.println((i + 1) + ". " + inv.get(i));
        }
        System.out.println("0. Volver");
        int op = entrada.leerInt(0, inv.size());
        if (op != 0) heroe.equipar(inv.get(op - 1));
    }
}