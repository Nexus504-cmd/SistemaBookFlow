/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;

import com.bookflow.bookflow_maven.daoimpl.*;
import com.bookflow.bookflow_maven.entidades.*;
/**
 *
 * @author Arana
 */
public class LectorF {
    //instanciamos LectorDAOIMPL
    LectorDAOIMPL lectordaoimpl = new LectorDAOIMPL();
    
    
    //##1 Metodo para el proceso de Prestamo ---Actividad Verificacion de Cliente
    public boolean validarCliente(Lector lector){
        if (lectordaoimpl.consultarByDNI(lector.getDni()) != null) {
            return true;     
        }     
        return false;
    
    };
    
}
