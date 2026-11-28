package juego;

import java.io.*;

public class Guardado {
    public static final int SLOTS = 3;

    private static String ruta(int slot) { return "partida" + slot + ".sav"; }

    public static boolean existe(int slot) { return new File(ruta(slot)).exists(); }

    public static boolean guardar(Partida partida, int slot) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ruta(slot)))) {
            out.writeObject(partida);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public static Partida cargar(int slot) {
        if (!existe(slot)) return null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ruta(slot)))) {
            return (Partida) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar: " + e.getMessage());
            return null;
        }
    }

    // Texto para mostrar en el menú, ej: "Ichigo (Segador) - Nivel 2"
    public static String descripcion(int slot) {
        Partida p = cargar(slot);
        if (p == null) return "(vacío)";
        return p.getHeroe().getNombre() + " (" + p.getHeroe().getTipo() + ") - Nivel "
                + p.getNivel().getNumero() + " - Heroe nv." + p.getHeroe().getNivel();
    }
}