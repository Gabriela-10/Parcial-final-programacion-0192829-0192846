package juego;

import armamento.*;
import personajes.Hero;
import personajes.heroes.*;

public class MenuPrincipal {
    private final Entrada entrada = new Entrada();
    private final Juego juego = new Juego(entrada);

    public void iniciar() {
        while (true) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Nueva partida");
            System.out.println("2. Cargar partida");
            System.out.println("3. Salir");

            switch (entrada.leerInt(1, 3)) {
                case 1 -> nuevaPartida();
                case 2 -> cargarPartida();
                case 3 -> { System.out.println("¡Hasta pronto!"); return; }
            }
        }
    }

    private void nuevaPartida() {
        System.out.print("Nombre de tu héroe: ");
        String nombre = entrada.leerLinea();
        if (nombre.isEmpty()) nombre = "Héroe";

        System.out.println("\nElige tu arma:");
        System.out.println("1. Arco Reishi   (arco, 20% de golpe crítico)");
        System.out.println("2. Espada de plata (espada, daño constante)");
        System.out.println("3. Zanpakuto     (katana con bankai)");

        Arma arma = switch (entrada.leerInt(1, 3)) {
            case 1 -> new Arco("Arco Reishi", 12, 0);
            case 2 -> new Espada("Espada de plata", 22, 0);
            default -> new Katana("Zanpakuto", 10, 0, "Bankai", 1.6, 3);
        };
        Hero heroe = new Quincy(nombre, arma);

        System.out.println("\n" + heroe);
        juego.jugar(new Partida(heroe));
    }

    private void cargarPartida() {
        System.out.println("\nElige una ranura (0 para volver):");
        for (int i = 1; i <= Guardado.SLOTS; i++) {
            System.out.println(i + ". " + Guardado.descripcion(i));
        }
        int slot = entrada.leerInt(0, Guardado.SLOTS);
        if (slot == 0) return;

        Partida p = Guardado.cargar(slot);
        if (p == null) {
            System.out.println("Esa ranura está vacía o el archivo no se pudo leer.");
            return;
        }
        System.out.println("Partida cargada.");
        juego.jugar(p);
    }
}