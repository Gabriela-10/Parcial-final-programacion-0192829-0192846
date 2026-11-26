package armamento;

import java.util.Random;

public class Daga extends Arma {
    private static final double PROB_GOLPE_DOBLE = 0.30;
    private final Random random = new Random();

    public Daga(String nombre, int danioBase, int precio) {
        super(nombre, danioBase, precio);
    }

    @Override
    public int calcularDanio(int ataqueUsuario) {
        // Rápida: poco daño por golpe, pero a veces golpea dos veces
        int danio = (ataqueUsuario + getDanioBase()) * 3 / 4;
        if (random.nextDouble() < PROB_GOLPE_DOBLE) {
            danio *= 2;
        }
        return danio;
    }

    @Override
    public String getTipo() { return "Daga"; }
}