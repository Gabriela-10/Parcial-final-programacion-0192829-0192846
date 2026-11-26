package armamento;

public class Espada extends Arma {

    public Espada(String nombre, int danioBase, int precio) {
        super(nombre, danioBase, precio);
    }

    @Override
    public int calcularDanio(int ataqueUsuario) {
        // Equilibrada
        return ataqueUsuario + getDanioBase();
    }

    @Override
    public String getTipo() { return "Espada"; }
}