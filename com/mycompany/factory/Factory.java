/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.factory;

import InterfaceFactory.InterfaceMethod;
import packageFactory.FactoryClass;

/**
 *
 * @author yulia
 */
public class Factory {

    public static void main(String[] args) {
        //Ejecutando el diseño factory. Invocamos los metodos a traves de 
        //objetos Interfaces que seran instanceados
        FactoryClass f = new FactoryClass();
        
        //mostramos reporte de clientes
        InterfaceMethod inter1 = f.getReporte("clientes");
        inter1.reporte();
        
        //mostramos reporte de inventario
        InterfaceMethod inter2 = f.getReporte("inventarios");
        inter2.reporte();
        
        //mostramos reporte de ventas
        InterfaceMethod inter3 = f.getReporte("ventas");
        inter3.reporte();
        
        //valor por defecto
        InterfaceMethod inter = f.getReporte("otro");
        inter.reporte();
    }
}
