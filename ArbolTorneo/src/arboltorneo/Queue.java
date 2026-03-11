/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package arboltorneo;

/**
 *
 * @author Yosbiel A
 */
public interface Queue <X> {
    
    void add(X item);
    
    X poll();
    
    X peek();
    
    boolean isEmpty();
    
}
