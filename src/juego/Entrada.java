package juego;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Entrada {
    private final Scanner sc = new Scanner(System.in);

    public String leerLinea() {
        try {
            return sc.nextLine().trim();
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada cerrada. Saliendo del juego...");
            System.exit(0);
            return "";
        }
    }

    public int leerInt(int min, int max) {
        while (true) {
            System.out.print("> ");
            try {
                int n = Integer.parseInt(leerLinea());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignorado) { }
            System.out.println("Opción inválida (" + min + "-" + max + ").");
        }
    }
}