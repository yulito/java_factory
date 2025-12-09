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
public class Ventas implements InterfaceMethod{
    
    public Ventas(){}
    
    @Override
    public void reporte(){
        System.out.println("Reporte de Ventas");
        System.out.println("(suponiendo que los datos los traemos de una base de datos)");
        System.out.println("""
                           1) boleta: 2323 - peras - cantidad 1 - total: $200
                           2) boleta: 2324 - manzanas - cantidad 3 - total: $750
                           """);
        System.out.println("");
    }
}
