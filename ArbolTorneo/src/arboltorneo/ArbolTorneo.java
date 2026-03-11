/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arboltorneo;

/**
 *
 * @author Yosbiel A
 */
public class ArbolTorneo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      CArbolBinario torneo = new CArbolBinario();
        
        System.out.println("TORNEO DE CUARTOS DE FINAL\n");
        
        torneo.construirTorneo();
        torneo.simularTorneo();
        torneo.mostrarCampeon();
        torneo.mostrarBracket();
    
}
}
