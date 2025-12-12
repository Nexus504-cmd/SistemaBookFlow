/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.bookflow.bookflow_maven.dao;

import java.util.Date;
import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;

/**
 *
 * @author Arana
 */
public interface Detalle_devolucionDAO {
         boolean insertar (Detalle_devolucion detalle_devolucion);
    boolean eliminar (int id);
    boolean actualizar (Detalle_devolucion detalle_devolucion);
    //boolean consultar ();
    List<Detalle_devolucion> listar();
    Detalle_devolucion consultarById(int id);
    List<Detalle_devolucion> consultarById_Devolucion(Devolucion devolucion);
    
}
