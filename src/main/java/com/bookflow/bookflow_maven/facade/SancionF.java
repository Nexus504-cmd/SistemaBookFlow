/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;

import com.bookflow.bookflow_maven.daoimpl.*;
import com.bookflow.bookflow_maven.entidades.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Arana
 */
public class SancionF {
    //instanciamos SancionDAOIMPL
    SancionDAOIMPL sanciondaoimpl = new SancionDAOIMPL();
    
    //##2 Metodo para el proceso de Prestamo ---Actividad Verificacion de Cliente
    public List<Sancion> listarSancionesActivas(Lector lector){
        if (sanciondaoimpl.consultarByLector(lector) != null) {
            List<Sancion> listasanciones = sanciondaoimpl.consultarByLector(lector);
            List<Sancion> listasancionesactivas = new ArrayList<>(); 
            
            for (Sancion s : listasanciones) {
                if (s.isActivo()) {
                    listasancionesactivas.add(s);
                }     
            }
            return listasancionesactivas;

        }
        return null;

    };
}
