/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.viaje2;

/**
 *
 * @author Usuario
 */
public class Aereo extends Viajero {
     private int tMaleta; 
    
    public void setMaleta(){
     
    System.out.println("Ingresar el tipo de maleta: 1 - morral, 2 - mediana, 3 - grande ");
    tMaleta= sc.nextInt();
    
    if (tMaleta == 1){
        recargo = 0; 
    } else if (tMaleta == 2){
        recargo = cB * 0.1;
    } else if (tMaleta == 3){
         recargo = cB * 0.15;
    }
        
    }
    
      @Override
    public double getTotal(){
        total = cB + recargo;
        return(total);
    }
    
}
