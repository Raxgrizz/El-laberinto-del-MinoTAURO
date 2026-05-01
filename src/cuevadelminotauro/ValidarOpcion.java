/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuevadelminotauro;

import java.util.Scanner;

/**
 *
 * @author ihcan
 */
public class ValidarOpcion {
    
    public static int ValidarOpcion(int min, int max, Scanner sn_key){
    
        int opcion;
        boolean valido = true;
        do{
           
        opcion = sn_key.nextInt();
       
        valido = opcion >= min && opcion <= max;
        
        if(!valido){
            System.out.println("Por favor elige una opcion válida.");
        }
        
        }while (!valido);
        
        return opcion;
        
    }
}
