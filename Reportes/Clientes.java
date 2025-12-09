/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Reportes;

import InterfaceFactory.InterfaceMethod;

/**
 *
 * @author yulia
 */
public class Clientes implements InterfaceMethod{
    
    private String nombre;
    private String rut;
    private String fono;
    private String email;
    
    public Clientes(){
        this.nombre = "Juan Rodriguez";
        this.rut = "17.333.444-8";
        this.fono = "+569 8888 7777";
        this.email = "juanchio.erre@gmail.com";
    }
    
    @Override
    public void reporte(){
        System.out.println("Reporte de Clientes desde la base de datos");
        System.out.println("Nombre: "+this.nombre+" - Rut: "+this.rut);
        System.out.println("Telefono: "+this.fono+" - Email: "+this.email);
        System.out.println("");
    }
}
