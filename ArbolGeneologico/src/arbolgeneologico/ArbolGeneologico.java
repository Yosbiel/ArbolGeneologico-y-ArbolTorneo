/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arbolgeneologico;

/**
 *
 * @author Yosbiel A
 */
public class ArbolGeneologico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          CArbolGeneral ej = new CArbolGeneral();
        
        // Punto 1
        ej.construirArbol();
        
        // Punto 2
        ej.verAntepasados("Pedro");
        ej.verAntepasados("Juan");
        
        // Punto 3
        ej.verDescendientes("Juan");
        
        // Punto 4
        // ej.eliminar("Luisa");
        // ej.verDescendientes("Juan"); // verificar
        
        // Punto 5
        ej.profundidad();
        
        // Punto 6
        ej.porGeneraciones();
    }
    
}
