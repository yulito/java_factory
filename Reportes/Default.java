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
public class Default implements InterfaceMethod {
    
    public Default(){}
    
    @Override
    public void reporte(){
        System.out.println("Valor por defecto");
        System.out.println("");
    }
}
