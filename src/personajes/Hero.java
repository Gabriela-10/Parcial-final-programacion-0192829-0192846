package personajes;

import armamento.Arma;
import java.util.ArrayList;
import java.util.List;

public abstract class Hero extends Personaje {
    private int presionEspiritual = 0;
    private int nivel = 1;
    private int experiencia = 0;
    private final List<Arma> inventario = new ArrayList<>();

    public Hero(String nombre, int vida, int ataque, Arma armaInicial) {
        super(nombre, vida, ataque);
        inventario.add(armaInicial);
        super.equipar(armaInicial);   // arma de inicio, no se compra
    }

    // Solo puedes equipar lo que tienes en el inventario
    @Override
    public boolean equipar(Arma arma) {
        return inventario.contains(arma) && super.equipar(arma);
    }

    public boolean comprar(Arma arma) {
        if (inventario.contains(arma)) return false;
        if (!puedeUsar(arma)) return false;
        if (presionEspiritual < arma.getPrecio()) return false;
        presionEspiritual -= arma.getPrecio();
        inventario.add(arma);
        return true;
    }

    public void ganarPresion(int cantidad) { 
        presionEspiritual += cantidad; 
    }

    public void ganarExperiencia(int xp) {
        experiencia += xp;
        while (experiencia >= nivel * 100) {
            experiencia -= nivel * 100;
            nivel++;
            aumentarVidaMaxima(15);
            setAtaque(getAtaque() + 2);
        }
    }

    public int getPresionEspiritual() { 
        return presionEspiritual; 
    }
    public int getNivel() { 
        return nivel; 
    }
    public int getExperiencia() { 
        return experiencia; 
    }
    public List<Arma> getInventario() { 
        return inventario; 
    }
}
