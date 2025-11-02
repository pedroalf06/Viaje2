/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.viaje2;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
abstract public class Viajero {
      Scanner sc = new Scanner (System.in);
   private String tDoc;
    private int id;
    private String nombre;
    private int edad;
    private String origen;
    private String destino;
    private double duracion;
    protected double cB;
    protected double recargo;
    protected double total; 

public void iDatos(){
    System.out.println("Ingresar Tipo de documento: ");
    tDoc = sc.nextLine();
    
    System.out.println("Ingresar numero de documento: ");
    id = sc.nextInt();
    sc.nextLine();
    System.out.println("Ingresar nombre: ");
    nombre = sc.nextLine();
    
    System.out.println("Ingresar edad: ");
    edad = sc.nextInt();
    sc.nextLine();
    System.out.println("Ingresar origen del viaje: ");
    origen = sc.nextLine(); 
    
    System.out.println("Ingresar destino del viaje: ");
    destino = sc.nextLine(); 
    
    System.out.println("Ingresar duracion del viaje en horas: ");
    duracion = sc.nextDouble(); 
    
    System.out.println("Ingresar costo del viaje: ");
    cB= sc.nextDouble(); 
    
    
}

public void mDatos(){
    
    System.out.println("tipo de documento: " + tDoc);
    System.out.println("numero de documento: " + id);
    System.out.println("nombre: " + nombre);
    System.out.println("edad: " + edad);
    System.out.println("origen: " + origen);
    System.out.println("destino: " + destino);
    System.out.println("duracion: " + duracion);
}

public abstract double getTotal();
    
}
