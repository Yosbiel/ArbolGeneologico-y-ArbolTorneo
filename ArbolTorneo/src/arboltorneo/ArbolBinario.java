package arboltorneo;
/**
 *
 * @author Yosbiel A
 */
public class ArbolBinario implements IArbolBinario {
    private NodoTorneo raiz;
    
    public ArbolBinario() {
        this.raiz = null;
    }
    
    @Override
    public void establecerRaiz(NodoTorneo raiz) {
        this.raiz = raiz;
    }
    
    @Override
    public NodoTorneo obtenerRaiz() {
        return raiz;
    }
    
    @Override
    public boolean isEmpty() {
        return raiz == null;
    }
    
    @Override
    public void preorden() {
        preordenRec(raiz);
        System.out.println();
    }
    
    private void preordenRec(NodoTorneo actual) {
        if (actual == null) return;
        System.out.print(actual + " ");
        preordenRec(actual.izquierda);
        preordenRec(actual.derecha);
    }
    
    @Override
    public void inorden() {
        inordenRec(raiz);
        System.out.println();
    }
    
    private void inordenRec(NodoTorneo actual) {
        if (actual == null) return;
        inordenRec(actual.izquierda);
        System.out.print(actual + " ");
        inordenRec(actual.derecha);
    }
    
    @Override
    public void postorden() {
        postordenRec(raiz);
        System.out.println();
    }
    
    private void postordenRec(NodoTorneo actual) {
        if (actual == null) return;
        postordenRec(actual.izquierda);
        postordenRec(actual.derecha);
        System.out.print(actual + " ");
    }
    
    @Override
    public void bfs() {
        if (raiz == null) return;
        
        LinkedQueue<NodoTorneo> cola = new LinkedQueue<>();
        cola.add(raiz);
        
        while (!cola.isEmpty()) {
            NodoTorneo actual = cola.poll();
            System.out.print(actual + " ");
            
            if (actual.izquierda != null) cola.add(actual.izquierda);
            if (actual.derecha != null) cola.add(actual.derecha);
        }
        System.out.println();
    }
    
    @Override
    public int altura() {
        return alturaRec(raiz);
    }
    
    private int alturaRec(NodoTorneo actual) {
        if (actual == null) return 0;
        int altIzq = alturaRec(actual.izquierda);
        int altDer = alturaRec(actual.derecha);
        return (altIzq > altDer ? altIzq : altDer) + 1;
    }
    
    @Override
    public int contarNodos() {
        return contarRec(raiz);
    }
    
    private int contarRec(NodoTorneo actual) {
        if (actual == null) return 0;
        return 1 + contarRec(actual.izquierda) + contarRec(actual.derecha);
    }
    
    @Override
    public NodoTorneo buscarNodo(String nombreEquipo) {
        return buscarRec(raiz, nombreEquipo);
    }
    
    private NodoTorneo buscarRec(NodoTorneo actual, String nombre) {
        if (actual == null) return null;
        
        if (nombre.equals(actual.equipo1) || nombre.equals(actual.equipo2)) {
            return actual;
        }
        
        NodoTorneo izq = buscarRec(actual.izquierda, nombre);
        if (izq != null) return izq;
        
        return buscarRec(actual.derecha, nombre);
    }
}

