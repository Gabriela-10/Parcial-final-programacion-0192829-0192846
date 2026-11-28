package armamento;

public class Katana extends Espada {

    private static final int CARGA_MAXIMA = 100;
    private static final int CARGA_POR_ATAQUE = 34;

    private final String nombreBankai;
    private final double multiplicador;
    private final int duracionTurnos;

    private int turnosRestantes = 0;
    private int carga = 0;

    public Katana(String nombre, int danioBase, int precio,
                  String nombreBankai, double multiplicador, int duracionTurnos) {
        super(nombre, danioBase, precio);
        this.nombreBankai = nombreBankai;
        this.multiplicador = multiplicador;
        this.duracionTurnos = duracionTurnos;
    }

    @Override
    public int calcularDanio(int ataqueUsuario) {
        int danio = super.calcularDanio(ataqueUsuario);

        if (estaBankaiActivo()) {
            danio = (int) (danio * multiplicador);
        } else {
            carga = Math.min(CARGA_MAXIMA, carga + CARGA_POR_ATAQUE);
        }
        return danio;
    }

    // ===== Habilidad: Bankai =====
    @Override
    public boolean tieneHabilidad() { 
        return true; 
    }

    @Override
    public boolean puedeActivarHabilidad() {
        return carga >= CARGA_MAXIMA && !estaBankaiActivo();
    }

    @Override
    public boolean activarHabilidad() {
        if (!puedeActivarHabilidad()) return false;
        turnosRestantes = duracionTurnos;
        carga = 0;
        return true;
    }

    @Override
    public void pasarTurno() {
        if (turnosRestantes > 0) turnosRestantes--;
    }

    public boolean estaBankaiActivo() { 
        return turnosRestantes > 0; 
    }

    public String getNombreBankai() { 
        return nombreBankai; 
    }
    public int getCarga() { 
        return carga; 
    }
    public int getCargaMaxima() { 
        return CARGA_MAXIMA; 
    }
    public int getTurnosRestantes() { 
        return turnosRestantes; 
    }

    @Override
    public String getTipo() { 
        return "Katana"; 
    }

    @Override
    public String toString() {
        String estado = estaBankaiActivo()
                ? nombreBankai + " ACTIVO (" + turnosRestantes + " turnos)"
                : "Carga: " + carga + "/" + CARGA_MAXIMA;
        return getTipo() + " " + getNombre() + " [Daño base: " + getDanioBase() + " | " + estado + "]";
    }
}