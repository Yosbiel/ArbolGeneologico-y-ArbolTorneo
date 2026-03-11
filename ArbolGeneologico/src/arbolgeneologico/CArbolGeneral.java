/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolgeneologico;

/**
 *
 * @author Yosbiel A
 */
public class CArbolGeneral {
      private ArbolGeneral<Persona> arbol;
    
    public CArbolGeneral() {
        arbol = new ArbolGeneral<>();
    }
    // 1- Construir árbol
     public void construirArbol() {
        Persona abuelo = new Persona("Carlos", "1940", "M");
        Persona abuela = new Persona("Maria", "1942", "F");
        Persona padre = new Persona("Juan", "1965", "M");
        Persona madre = new Persona("Ana", "1967", "F");
        Persona hijo = new Persona("Pedro", "1990", "M");
        Persona hija = new Persona("Luisa", "1992", "F");
        Persona nieto = new Persona("Carlitos", "2015", "M");
        
        NodoGeneral<Persona> nAbuelo = new NodoGeneral<>(abuelo);
        NodoGeneral<Persona> nAbuela = new NodoGeneral<>(abuela);
        NodoGeneral<Persona> nPadre = new NodoGeneral<>(padre);
        NodoGeneral<Persona> nMadre = new NodoGeneral<>(madre);
        NodoGeneral<Persona> nHijo = new NodoGeneral<>(hijo);
        NodoGeneral<Persona> nHija = new NodoGeneral<>(hija);
        NodoGeneral<Persona> nNieto = new NodoGeneral<>(nieto);
        
        arbol.establecerRaiz(nAbuelo);
        arbol.agregarHijo(nAbuelo, nAbuela);
        arbol.agregarHijo(nAbuelo, nPadre);
        arbol.agregarHijo(nPadre, nMadre);
        arbol.agregarHijo(nPadre, nHijo);
        arbol.agregarHijo(nPadre, nHija);
        arbol.agregarHijo(nHijo, nNieto);
        
        System.out.println("Árbol construido");
    }
     
    // PUNTO 2: Buscar antepasados
    public void verAntepasados(String nombre) {
        Persona p = new Persona(nombre, "", "");
        NodoGeneral<Persona> nodo = arbol.buscarNodo(p);
        
        if (nodo == null) {
            System.out.println(nombre + " no existe");
            return;
        }
        
        System.out.println("\nAntepasados de " + nombre + ":");
        buscarAnte(arbol.obtenerRaiz(), nodo, "");
    }
    
    private boolean buscarAnte(NodoGeneral<Persona> actual, NodoGeneral<Persona> buscado, String camino) {
        if (actual == null) return false;
        if (actual == buscado) {
            if (!camino.isEmpty()) System.out.println("  " + camino);
            else System.out.println("  " + actual.getInfo().getNombre() + " es la raíz");
            return true;
        }
        
        NodoGeneral<Persona> hijo = actual.getPrimerHijo();
        while (hijo != null) {
            String nuevo = camino.isEmpty() ? actual.getInfo().getNombre() : 
                          camino + " -> " + actual.getInfo().getNombre();
            if (buscarAnte(hijo, buscado, nuevo)) return true;
            hijo = hijo.getSiguienteHermano();
        }
        return false;
    }
    
    // PUNTO 3: Listar descendientes
    public void verDescendientes(String nombre) {
        Persona p = new Persona(nombre, "", "");
        NodoGeneral<Persona> nodo = arbol.buscarNodo(p);
        
        if (nodo == null) {
            System.out.println(nombre + " no existe");
            return;
        }
        
        System.out.println("\nDescendientes de " + nombre + ":");
        if (nodo.getPrimerHijo() == null) {
            System.out.println("  No tiene hijos");
            return;
        }
        
        LinkedQueue<NodoGeneral<Persona>> cola = new LinkedQueue<>();
        cola.add(nodo.getPrimerHijo());
        cola.add(null);
        
        int nivel = 1;
        System.out.println("  Nivel " + nivel + ":");
        
        while (!cola.isEmpty()) {
            NodoGeneral<Persona> actual = cola.poll();
            
            if (actual == null) {
                if (!cola.isEmpty()) {
                    nivel++;
                    System.out.println("\n  Nivel " + nivel + ":");
                    cola.add(null);
                }
                continue;
            }
            
            System.out.print("    " + actual.getInfo().getNombre());
            
            NodoGeneral<Persona> hijo = actual.getPrimerHijo();
            while (hijo != null) {
                cola.add(hijo);
                hijo = hijo.getSiguienteHermano();
            }
        }
        System.out.println();
    }
    
    // PUNTO 4: Eliminar rama
    public void eliminar(String nombre) {
        Persona p = new Persona(nombre, "", "");
        
        if (arbol.obtenerRaiz().getInfo().equals(p)) {
            System.out.println("No se puede eliminar la raíz");
            return;
        }
        
        boolean ok = eliminarRama(arbol.obtenerRaiz(), p);
        if (ok) System.out.println(nombre + " y sus descendientes eliminados");
        else System.out.println(nombre + " no encontrado");
    }
    
    private boolean eliminarRama(NodoGeneral<Persona> actual, Persona buscado) {
        if (actual == null) return false;
        
        NodoGeneral<Persona> hijo = actual.getPrimerHijo();
        NodoGeneral<Persona> anterior = null;
        
        while (hijo != null) {
            if (hijo.getInfo().equals(buscado)) {
                if (anterior == null) actual.setPrimerHijo(hijo.getSiguienteHermano());
                else anterior.setSiguienteHermano(hijo.getSiguienteHermano());
                return true;
            }
            if (eliminarRama(hijo, buscado)) return true;
            anterior = hijo;
            hijo = hijo.getSiguienteHermano();
        }
        return false;
    }
    
    // PUNTO 5: Profundidad
    public void profundidad() {
        System.out.println("\nProfundidad del árbol: " + arbol.altura());
    }   
    // PUNTO 6: Recorrido por generaciones
    public void porGeneraciones() {
        System.out.println("\nÁrbol por generaciones:");
        
        LinkedQueue<NodoGeneral<Persona>> cola = new LinkedQueue<>();
        cola.add(arbol.obtenerRaiz());
        cola.add(null);
        
        int gen = 1;
        System.out.println("Gen " + gen + ":");
        
        while (!cola.isEmpty()) {
            NodoGeneral<Persona> actual = cola.poll();
            
            if (actual == null) {
                if (!cola.isEmpty()) {
                    gen++;
                    System.out.println("\nGen " + gen + ":");
                    cola.add(null);
                }
                continue;
            }
            
            System.out.print("  " + actual.getInfo().getNombre());
            
            NodoGeneral<Persona> hijo = actual.getPrimerHijo();
            while (hijo != null) {
                cola.add(hijo);
                hijo = hijo.getSiguienteHermano();
            }
        }
        System.out.println();
    }
}
