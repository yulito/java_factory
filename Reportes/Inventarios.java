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
public class Inventarios implements InterfaceMethod{    
    
    public Inventarios(){}        
    
    @Override
    public void reporte(){
        System.out.println("Reporte de inventario");
        System.out.println("(suponiendo que los datos los traemos de una base de datos)");
        System.out.println("""
                           1) peras - cantidad: 4
                           2) manzanas - cantidad: 8
                           3) sandias - cantidad: 24
                           4) melones - cantidad 6
                           """);
        System.out.println("");
    }
}
