package armamento;

import java.util.Random;

public class Arco extends Arma {
    private static final double PROB_CRITICO = 0.20;
    private final Random random = new Random();

    public Arco(String nombre, int danioBase, int precio) {
        super(nombre, danioBase, precio);
    }

    @Override
    public int calcularDanio(int ataqueUsuario) {
        int danio = ataqueUsuario + getDanioBase();
        if (random.nextDouble() < PROB_CRITICO) {
            danio *= 2;   // crítico
        }
        return danio;
    }

    @Override
    public String getTipo() { return "Arco"; }
}