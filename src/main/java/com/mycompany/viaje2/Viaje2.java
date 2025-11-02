/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.viaje2;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Viaje2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Terrestre te = new Terrestre();
        Aereo ae = new Aereo();
        int opc;
        boolean salir = true;
        
        do {
        System.out.println();
        System.out.println();
        System.out.println("########### MENU ##################");
        System.out.println("Ingrese la opcion que desea:");
        System.out.print("1 - Viaje terrestre: ");
        System.out.print("2 - Viaje aereo: ");
        System.out.print("3 - Salir: ");
        opc = sc.nextInt();
        switch(opc){
        
            case 1:
               System.out.println("***************Viaje Terrestre******************"); 
                te.iDatos();
                te.setvehiculo();
               System.out.println();
                te.mDatos();
                System.out.println("Total del viaje terrestre es = "+ te.getTotal()) ;
                break;
            case 2:
                System.out.println("***************Viaje Aereo******************");
                ae.iDatos();
                ae.setMaleta();
                System.out.println();
                ae.mDatos();
                System.out.println("Total del viaje aereo es = "+ ae.getTotal()) ;
                break;
                
            case 3:
                salir = false;
                System.out.println("Gracias por su compra");
                break;
                
            default:
                System.out.println("Opcion incorrecta, intentelo de nuevo ");
        }
        }while(salir);
    }
}
