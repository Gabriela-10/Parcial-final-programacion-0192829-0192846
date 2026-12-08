package juego.tienda;

import armamento.*;
import juego.Entrada;
import personajes.Hero;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class Tienda {

    private final List<Supplier<Arma>> catalogo = Arrays.<Supplier<Arma>>asList(
        () -> new Espada("Espada de hierro", 10, 50),
        () -> new Espada("Espada de acero", 16, 80),
        () -> new Arco("Arco largo", 14, 50),
        () -> new Arco("Arco compuesto", 18, 100),
        // Las armas del menú de inicio también se pueden comprar (la que elegiste al empezar no se ofrece)
        () -> new Arco("Arco Reishi", 12, 40),
        () -> new Katana("Zanpakuto", 16, 100, "Bankai", 1.6, 3),
        () -> new Espada("Espada de plata", 20, 150)
    );

    // Lo que ese héroe puede usar y todavía no tiene
    public List<Arma> ofertasPara(Hero heroe) {
        return catalogo.stream()
                .map(Supplier::get)
                .filter(heroe::puedeUsar)
                .filter(a -> heroe.getInventario().stream()
                .noneMatch(i -> i.getNombre().equals(a.getNombre())))
                .toList();
    }

    // Menú de terminal
    public void abrir(Hero heroe, Entrada entrada) {
        while (true) {
            List<Arma> ofertas = ofertasPara(heroe);
            System.out.println("\n===== TIENDA =====  Presión espiritual: " + heroe.getPresionEspiritual());
            if (ofertas.isEmpty()) {
                System.out.println("No hay nada nuevo para ti.");
                return;
            }
            for (int i = 0; i < ofertas.size(); i++) {
                System.out.println((i + 1) + ". " + ofertas.get(i));
            }
            System.out.println("0. Salir");

            int op = entrada.leerInt(0, ofertas.size());
            if (op == 0) return;

            Arma elegida = ofertas.get(op - 1);
            System.out.println(heroe.comprar(elegida)
                    ? "Compraste " + elegida.getNombre() + "."
                    : "No tienes suficiente presión espiritual.");
        }
    }
}