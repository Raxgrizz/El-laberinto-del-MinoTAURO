/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuevadelminotauro;

import static cuevadelminotauro.ValidarOpcion.ValidarOpcion;
import java.util.Scanner;

/**
 *
 * @author ihcan
 */
public class GameManager {

    private Scanner sn_key;
    private Protag protag;
    private Mino mino;
    private int turnos;
    private boolean quiereJugar;

    public GameManager() {

        sn_key = new Scanner(System.in);
        protag = new Protag(100, "");
        mino = new Mino(250, "MinoTAURO");
        turnos = 1;
        quiereJugar = true;
    }

    public void iniciarAventura() {

        String nombre;

        Bienvenida();
        nombre = sn_key.next();
        protag.setNombre(nombre);
        Introduccion();

        while (mino.isVivo() && protag.isVivo() && quiereJugar) {
            
            CabeceraTurno();
            Seleccionar();
            
            if(quiereJugar){
                turnoMino();
                mino.reduccionBuffo();
                protag.reduccionBuffo();
                mino.comprobacionVida();
                protag.comprobacionVida();

                turnos++;
            }
 
        }
        if(!mino.isVivo()){
            victoria();
        }else if(!protag.isVivo()){
            derrota();
        }else{
            huir();
        }
        

    }

    public void Bienvenida() {
        System.out.print("========== El bosque del MinoTAURO ==========\n\nPor favor introduce tu nombre aventurer@: ");

    }

    public void Introduccion() {
        System.out.print("\n\n");
        System.out.println(protag.getNombre() + " estás a punto de entrar en la cámara del MinoTAURO, estás nervios@, pero estás preparad@ para esta batalla");
        System.out.println("Llevas toda la vida esperando el momento de tu venganza, aprendiste el hechizo de Supervelocidad para hacerte inalcancable,");
        System.out.println("y la Lanza de Rayos que provoca ataques devastadores aunque imprecisos. Te armas de valor y entras:");
        System.out.println("\n\nLlegas al centro de la cámara y escuchas un llanto estremecedor... ¡ES EL MINO-TAURO!\n\n\n");
    }

    public void CabeceraTurno() {
        System.out.println("============ Turno " + turnos + " ============\n");
        System.out.println("MinoTAURO          ♥" + mino.getVidaActual() + " / " + mino.getVidaMaxima());
        if (mino.getContadorBuffos() != 0) {
            System.out.println("                    Turnos restantes de Mega Defensa: " + mino.getContadorBuffos());
        }
        System.out.println("\n\n       VS\n\n\n" + protag.getNombre() + "            ♥" + protag.getVidaActual() + " / " + protag.getVidaMaxima());
        if (protag.getContadorBuffos() != 0) {
            System.out.println("                    Turnos restantes de Super Velocidad: " + protag.getContadorBuffos() + "\n");
        }
        System.out.println("\n==================================\n");
    }

    public void Submenu() {
        System.out.println("1.");
    }

    public void Seleccionar() {
        boolean decidido = true;
        int opcion;
        int opcionh;

        do {
            System.out.println("¿Que deseas hacer?   1.Ataque básico 2.Habilidades 3.Huir");
            opcion = ValidarOpcion(1, 3, sn_key);
            decidido = true;

            switch (opcion) {

                case 1:
                    mino.recibirDano(protag.atacar());
                    break;
                case 2:
                    System.out.println("|_\n  1. Supervelocidad 2.Lanza de Rayos 3.Curación 4.Atrás");
                    opcionh = ValidarOpcion(1, 4, sn_key);
                    if (opcionh >= 1 && opcionh <= 3) {
                        mino.recibirDano(protag.habilidad(opcionh));
                    } else {
                        decidido = false;
                    }
                    break;
                case 3:
                    quiereJugar = false;
                    break;
            }
        } while (!decidido);
    }

    public void turnoMino() {

        int rollMino = (int) (Math.random() * 100 + 1);

        if (rollMino <= 55) {
            System.out.println("\nEl " + mino.getNombre() + " se abalanza sobre ti.");
            protag.recibirDano(mino.atacar());

        } else if (rollMino > 55 && rollMino < 80) {
            mino.megaDefensa();
        } else {
            System.out.println("\nEl " + mino.getNombre() + " utiliza su mordisco de perro rata en tu contra.");
            protag.recibirDano(mino.habilidad());
        }
    }

    public void victoria() {
        System.out.println(protag.getNombre() + " vence al " + mino.getNombre() + " tras asestar el golpe definitivo cumpliendo así su venganza.\nNunca tuvo que sentarse en su regazo y abrir esa boca apestosa, eso fue su propia ruina. ");
        System.out.println(protag.getNombre() + " camina hacia el atardecer, agotad@ tras una batalla épica. De tal legendario enfrentamiento, se escribirán historias y baladas \n");
        System.out.println("******************** FIN ********************");
    }

    public void derrota() {
        System.out.println(protag.getNombre() + " cae ante el fatal golpe del " + mino.getNombre() + " y este no duda en sacar su cara de rata para celebrar su victoria y abre su boca maloliente haciendo que el mundo entero huela\nsu asqueroso sarro.");
        System.out.println("******************** FIN ********************");
    }

    public void huir() {
        System.out.println(protag.getNombre() + " huye del combate, haciendo así que el reinado de terror causado por la boca apestosa del " + mino.getNombre() + " siga maloliendo el mundo.");
        System.out.println("******************** FIN ********************");
    }

}
