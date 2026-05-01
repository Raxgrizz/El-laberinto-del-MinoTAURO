/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuevadelminotauro;

/**
 *
 * @author ihcan
 */
public abstract class Ente {
    
    private int vidaMaxima;
    private int vidaActual;
    private String nombre;
    private boolean vivo;
    private int contadorBuffos;

    public Ente(int vidaMaxima, String nombre) {
        this.vidaMaxima = vidaMaxima;
        vidaActual = vidaMaxima;
        this.nombre = nombre;
        vivo = true;
        contadorBuffos = 0;
    }
    
    public void recibirDano(int danoRecibido){
        
        vidaActual -= danoRecibido;
    }
    public void comprobacionVida(){
        if(vidaActual <= 0){
            vivo = false;
        }
    }
    public abstract int atacar();

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isVivo() {
        return vivo;
    }
    public void reduccionBuffo(){
        contadorBuffos--;
        if(contadorBuffos < 0){
            contadorBuffos = 0;
        }
    }

    public int getContadorBuffos() {
        return contadorBuffos;
    }

    protected void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }

    protected void setVidaActual(int vidaActual) {
        this.vidaActual = vidaActual;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected void setEstaVivo(boolean estaVivo) {
        this.vivo = estaVivo;
    }

    protected void setContadorBuffos(int contadorBuffos) {
        this.contadorBuffos = contadorBuffos;
    }
    
    
}
