package arboltorneo;

public class CArbolBinario {
    private ArbolBinario arbol;
    
    public CArbolBinario() {
        arbol = new ArbolBinario();
    }
    
    public void construirTorneo() {
        String[] equipos = {
            "Real Madrid", "Barcelona", "Bayern", "Manchester City",
            "PSG", "Liverpool", "Inter", "Milan"
        };
        
        NodoTorneo qf1 = new NodoTorneo(equipos[0], equipos[1], "QF1");
        NodoTorneo qf2 = new NodoTorneo(equipos[2], equipos[3], "QF2");
        NodoTorneo qf3 = new NodoTorneo(equipos[4], equipos[5], "QF3");
        NodoTorneo qf4 = new NodoTorneo(equipos[6], equipos[7], "QF4");
        
        NodoTorneo sf1 = new NodoTorneo("", "", "Semi1");
        NodoTorneo sf2 = new NodoTorneo("", "", "Semi2");
        sf1.izquierda = qf1;
        sf1.derecha = qf2;
        sf2.izquierda = qf3;
        sf2.derecha = qf4;
        
        NodoTorneo finalNodo = new NodoTorneo("", "", "Final");
        finalNodo.izquierda = sf1;
        finalNodo.derecha = sf2;
        
        arbol.establecerRaiz(finalNodo);
        System.out.println("Torneo listo");
    }
    
    public void simularTorneo() {
        System.out.println("\nSIMULANDO");
        simular(arbol.obtenerRaiz());
    }
    
    private String simular(NodoTorneo nodo) {
        if (nodo == null) return null;
        
        if (nodo.izquierda == null && nodo.derecha == null) {
            nodo.ganador = Math.random() > 0.5 ? nodo.equipo1 : nodo.equipo2;
            System.out.println(nodo.ronda + ": " + nodo.equipo1 + " vs " + nodo.equipo2 + " -> Gana " + nodo.ganador);
            return nodo.ganador;
        }
        
        String ganadorIzq = simular(nodo.izquierda);
        String ganadorDer = simular(nodo.derecha);
        
        nodo.equipo1 = ganadorIzq;
        nodo.equipo2 = ganadorDer;
        nodo.ganador = Math.random() > 0.5 ? ganadorIzq : ganadorDer;
        
        System.out.println(nodo.ronda + ": " + nodo.equipo1 + " vs " + nodo.equipo2 + " -> Gana " + nodo.ganador);
        
        return nodo.ganador;
    }
    
    public void mostrarBracket() {
        NodoTorneo raiz = arbol.obtenerRaiz();
        if (raiz == null) {
            System.out.println("No hay torneo");
            return;
        }
        
        System.out.println("\n" + raiz);
        if (raiz.izquierda != null) mostrarSemi(raiz.izquierda, " ├─ ");
        if (raiz.derecha != null) mostrarSemi(raiz.derecha, " └─ ");
    }
    
    private void mostrarSemi(NodoTorneo semi, String prefijo) {
        System.out.println(prefijo + semi);
        if (semi.izquierda != null) {
            System.out.println((prefijo.contains("├") ? " │   ├─ " : "     ├─ ") + semi.izquierda);
        }
        if (semi.derecha != null) {
            System.out.println((prefijo.contains("├") ? " │   └─ " : "     └─ ") + semi.derecha);
        }
    }
    
    public void mostrarCampeon() {
        NodoTorneo raiz = arbol.obtenerRaiz();
        if (raiz != null && raiz.ganador != null) {
            System.out.println("\nCAMPEON: " + raiz.ganador);
        }
    }
}