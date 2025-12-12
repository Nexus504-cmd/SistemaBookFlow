/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.bookflow.bookflow_maven.dao;

import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;

/**
 *
 * @author Arana
 */
public interface PrestamoDAO {
         boolean insertar (Prestamo prestamo);
    boolean eliminar (int id);
    boolean actualizar (Prestamo prestamo);
    //boolean consultar ();
    List<Prestamo> listar();
    Prestamo consultarById(int id);
    List<Prestamo> consultarByLector(Lector lector);
    
    Prestamo consultarLast();
    
}
