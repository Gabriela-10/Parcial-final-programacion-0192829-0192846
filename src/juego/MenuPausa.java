package juego;

public class MenuPausa {
    private final Entrada entrada;

    public MenuPausa(Entrada entrada) { this.entrada = entrada; }

    // true = el jugador quiere salir al menú principal
    public boolean abrir(Partida partida) {
        while (true) {
            System.out.println("\n===== PAUSA =====");
            System.out.println("1. Reanudar");
            System.out.println("2. Guardar partida");
            System.out.println("3. Salir al menú principal");
            switch (entrada.leerInt(1, 3)) {
                case 1 -> { return false; }
                case 2 -> guardar(partida);
                case 3 -> {
                    System.out.println("¿Salir sin guardar? 1. Sí  2. No");
                    if (entrada.leerInt(1, 2) == 1) return true;
                }
            }
        }
    }

    public void guardar(Partida partida) {
        System.out.println("\nElige una ranura:");
        for (int i = 1; i <= Guardado.SLOTS; i++) {
            System.out.println(i + ". " + Guardado.descripcion(i));
        }
        int slot = entrada.leerInt(1, Guardado.SLOTS);
        if (Guardado.existe(slot)) {
            System.out.println("Esa ranura tiene datos. ¿Sobrescribir? 1. Sí  2. No");
            if (entrada.leerInt(1, 2) == 2) return;
        }
        if (Guardado.guardar(partida, slot)) System.out.println("Partida guardada.");
    }
}