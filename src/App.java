import armamento.*;
import armamento.equipo.*;
import personajes.Hero;
import personajes.heroes.*;

public class App {
    public static void main(String[] args) {
        Segador ichigo = new Segador("Ichigo");
        Quincy uryu = new Quincy("Uryu");
        uryu.equiparArmadura(new Armadura("Túnica", 3, 0));

        System.out.println(ichigo);
        System.out.println(uryu);

        // Compras
        ichigo.ganarPresion(150);
        Arma daga = new Daga("Daga venenosa", 8, 80);
        System.out.println("\nIchigo compra daga: " + ichigo.comprar(daga));
        System.out.println("Ichigo compra arco: " + ichigo.comprar(new Arco("Arco largo", 12, 50)));  // false
        System.out.println("Presión restante: " + ichigo.getPresionEspiritual());
        System.out.println("Ichigo equipa daga: " + ichigo.equipar(daga));
        ichigo.equipar(ichigo.getInventario().get(0));   // vuelve a Zangetsu

        // Combate
        System.out.println("\n--- Combate ---");
        int turno = 1;
        while (ichigo.estaVivo() && uryu.estaVivo()) {
            System.out.println("Turno " + turno++);

            if (ichigo.getArma().puedeActivarHabilidad()) {
                ichigo.getArma().activarHabilidad();
                System.out.println("  ¡BANKAI!");
            }
            int d1 = ichigo.atacar(uryu);
            System.out.println("  Ichigo golpea a Uryu: " + d1 + " -> vida " + uryu.getVida());
            ichigo.pasarTurno();

            if (!uryu.estaVivo()) break;

            int d2 = uryu.atacar(ichigo);
            System.out.println("  Uryu golpea a Ichigo: " + d2 + " -> vida " + ichigo.getVida());
            uryu.pasarTurno();
        }
        System.out.println(ichigo.estaVivo() ? "Gana Ichigo" : "Gana Uryu");
    }
}