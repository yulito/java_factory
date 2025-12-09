/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package packageFactory;

import InterfaceFactory.InterfaceMethod;
import Reportes.Clientes;
import Reportes.Default;
import Reportes.Inventarios;
import Reportes.Ventas;

/**
 *
 * @author yulia
 */
public class FactoryClass {
    
    //debemos de crear una funcion que devuelva un objeto Interface
    //esto nos permite retornar cualquier clase que sobreescriba la interface implementada
    //de lo contrario abria que especificar que clase devolver (public Clientes getReporte...) y eso no queremos
    public InterfaceMethod getReporte(String opcion){
    
        if(opcion == null){
            return new Default();
        }else if(opcion.equalsIgnoreCase("clientes")){
            return new Clientes();
        }else if(opcion.equalsIgnoreCase("inventarios")){
            return new Inventarios();
        }else if(opcion.equalsIgnoreCase("ventas")){
            return new Ventas();
        }else{
            return new Default();
        }
    }

}
