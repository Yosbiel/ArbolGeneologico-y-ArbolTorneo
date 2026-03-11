package arboltorneo;

public interface IArbolBinario {
    void establecerRaiz(NodoTorneo raiz);
    NodoTorneo obtenerRaiz();
    boolean isEmpty();
    void preorden();
    void inorden();
    void postorden();
    void bfs();
    int altura();
    int contarNodos();
    NodoTorneo buscarNodo(String nombreEquipo);
}




