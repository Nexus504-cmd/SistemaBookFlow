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
public interface SeccionDAO {
    boolean insertar (Seccion seccion);
    boolean eliminar (int id);
    boolean actualizar (Seccion seccion);
    //boolean consultar ();
    List<Seccion> listar();
    
    Seccion consultarById(int id);
    Seccion consultarBySeccion(String seccion);
}
