package arboltorneo;

/**
 *
 * @author Yosbiel A
 */
public class NodoTorneo {
    public String equipo1;
    public String equipo2;
    public String ganador;
    public String ronda;
    public NodoTorneo izquierda;
    public NodoTorneo derecha;
    
    public NodoTorneo(String equipo1, String equipo2, String ronda) {
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
        this.ronda = ronda;
        this.ganador = null;
        this.izquierda = null;
        this.derecha = null;
    }
    
    @Override
    public String toString() {
        if (ganador == null) {
            return ronda + ": " + equipo1 + " vs " + equipo2;
        } else {
            return ronda + ": " + equipo1 + " vs " + equipo2 + " (gana " + ganador + ")";
        }
    }
}
