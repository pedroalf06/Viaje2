/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.viaje2;

/**
 *
 * @author Usuario
 */
public class Terrestre extends Viajero {
    
     private int tVehiculo;
    
    public void setvehiculo() {
    
    System.out.println("Ingresar el tipo de vehiculo: 1 - bus, 2 - minibus, 3 - coche ");
    tVehiculo= sc.nextInt();
    
    if (tVehiculo == 1){
        recargo = 0; 
    } else if (tVehiculo == 2){
        recargo = cB * 0.1;
    } else if (tVehiculo == 3){
         recargo = cB * 0.15;
    }
    
}
    @Override
    public double getTotal(){
        total = cB + recargo;
        return(total);
    }
    
}
