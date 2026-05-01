/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuevadelminotauro;

/**
 *
 * @author ihcan
 */
public class Protag extends Ente {

    public Protag(int vidaMaxima, String nombre) {
        super(vidaMaxima, nombre);
    }

    @Override
    public int atacar() {
        
        int rolCrit;
        int dano;
        dano = (int) (Math.random() * 10) + 16; // Daño entre 16 y 25
        rolCrit = (int) (Math.random() * 100 + 1);
        
        if(rolCrit <= 25 && this.getContadorBuffos() != 0){
            
            dano *= 2;
            System.out.println("\nLe has atacado con todas tus fuerzas y le has hecho "+dano+" de daño. ¡UN GOLPE CRITICO!\n");
        }else{
            System.out.println("\nLe has hecho "+dano+" de daño.\n");
        }
        
        
        return dano;
    }

    public int habilidad(int opcion) {
        
        switch(opcion){
            case 1:
                System.out.println("\n\nUsas tu Súper Velocidad. ¡Ahora tienes un 50% de probabilidad de esquivar y un 25% de impacto crítico!\n");
                this.setContadorBuffos(3);
                return 0;
            case 2:
                int dano = (int) (Math.random() * 36) + 30; // Daño entre 60 y 95
                int probAcertar = (int) (Math.random() * 100 + 1);
                int rolCrit = (int) (Math.random() * 100 + 1);
                
                if(probAcertar >= 40){
                    System.out.println("\n⚡⚡Alzas tu mano y del cielo cae un rayo justo en ella formando una lanza de rayos.⚡⚡");
                    if(rolCrit <= 25 && this.getContadorBuffos() != 0){
                        dano *=2;
                        System.out.println("⚡⚡¡Lanzas el rayo con todas tus fuerzas y el MinoTAURO sufre una electrocución de 20 millones de voltios\nrealizando "+dano+" de daño! ¡UN GOLPE CRÍTICO!⚡⚡\n");
                        return dano;
                    }else{
                        System.out.println("⚡⚡Lanzas el rayo que impacta directamente en tu enemigo que recibe "+dano+" de daño.⚡⚡\n");
                        return dano;
                    }
                }else{
                    System.out.println("\nAlzas tu mano esperando que caiga un rayo del cielo, pero el rayo no cae en tu mano. El ataque falló.\n");
                    return 0;
                }
            default:
                int cura = (int) (Math.random() * 26) + 10; // cura entre 10 y 35.
                System.out.println("♥ Rezas a los cielos para que te den un poco mas de fuerza para seguir luchando. Te curas "+cura+" de vida. ♥\n" );
                this.setVidaActual(this.getVidaActual()+ cura);
                
                if(this.getVidaActual()> this.getVidaMaxima()){
                    this.setVidaActual(this.getVidaMaxima());
                }
                
                return 0;
        }   
   
    }

    @Override
    public void recibirDano(int danoRecibido) {
        int probEsquivar = (int) (Math.random() * 100 + 1);
        
        if(this.getContadorBuffos() != 0 && probEsquivar <=50 ){
            System.out.println("¡\n"+this.getNombre()+" ha esquivado el ataque!\n");
        }else{
            this.setVidaActual(this.getVidaActual() - danoRecibido);
        }
    }
    
}
