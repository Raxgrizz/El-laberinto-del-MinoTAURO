/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuevadelminotauro;

/**
 *
 * @author ihcan
 */
public class Mino extends Ente {

    public Mino(int vidaMaxima, String nombre) {
        super(vidaMaxima, nombre);
    }

    @Override
    public int atacar() {

        int dano = (int) (Math.random() * 12) + 3; // daño entre 3 y 14

        if (this.getVidaActual() < this.getVidaMaxima() * 0.25) {
            dano *= 2; 
            System.out.println("¡" + this.getNombre() + " se siente acorralado y te infringe " + dano + " de daño!.");
            return dano;

        } else {
            System.out.println(this.getNombre() + " te infringe " + dano + " de daño.");

            return dano;
        }

    }

    public void megaDefensa() {
        System.out.println("\n¡El pelaje de el " + this.getNombre() + " se vuelve roñoso y se endurece haciendo que el próximo ataque sólo le inflinja la mitad de daño!\n");
        this.setContadorBuffos(2);

    }

    public int habilidad() {

        int dano = (int) (Math.random() * 7) + 19; // Daño entre 19 y 25

        if (this.getVidaActual() < this.getVidaMaxima()* 0.25) {
            dano *= 2; 
            System.out.println("¡" + this.getNombre() + " está entre la espada y la pared y con sus fauces te infringe " + dano + " de daño!.");
            return dano;
        } else {
            
            System.out.println(this.getNombre() + " te infringe " + dano + " de daño con sus dientes sarrosos.\n");
            return dano;

        }
        
    }

    @Override
    public void recibirDano(int danoRecibido) {
        
        if(this.getContadorBuffos() != 0){
            System.out.println("\nLa roñosa defensa del "+this.getNombre()+" ha parado parte de tu ataque.");
            this.setVidaActual(this.getVidaActual() - (danoRecibido/2));
        }else{
            this.setVidaActual(this.getVidaActual() - danoRecibido);
        }
    }
}
