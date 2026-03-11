/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arboltorneo;

/**
 *
 * @author Yosbiel A
 */
public class NodoBinario<X> {
    protected X info;
    protected NodoBinario<X> izquierdo;
    protected NodoBinario<X> derecho;
    
    public NodoBinario(X info) {
        this.info = info;
        this.izquierdo = null;
        this.derecho = null;
    }
    
    public X getInfo() {
        return info;
    }
    
    public void setInfo(X info) {
        this.info = info;
    }
    
    public NodoBinario<X> getIzquierdo() {
        return izquierdo;
    }
    
    public void setIzquierdo(NodoBinario<X> izquierdo) {
        this.izquierdo = izquierdo;
    }
    
    public NodoBinario<X> getDerecho() {
        return derecho;
    }
    
    public void setDerecho(NodoBinario<X> derecho) {
        this.derecho = derecho;
    }
    
    public boolean esHoja() {
        return izquierdo == null && derecho == null;
    }
}
