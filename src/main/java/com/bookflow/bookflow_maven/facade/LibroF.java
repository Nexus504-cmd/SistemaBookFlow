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
public class LibroF {
    //instanciamos LibroDAOIMPL
    LibroDAOIMPL librodaoimpl = new LibroDAOIMPL();

    
    //##3 Metodo para el proceso de Prestamo ---Actividad Busqueda de Libro 
    public Libro buscarLibroporTitulo(Libro libro){
        if (librodaoimpl.consultarByTitulo(libro.getTitulo())!= null) {
            return librodaoimpl.consultarByTitulo(libro.getTitulo()); 
        }
        return null;
    }
}
