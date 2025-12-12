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
public interface DevolucionDAO {

    boolean insertar(Devolucion devolucion);

    boolean eliminar(int id);

    boolean actualizar(Devolucion devolucion);

    //boolean consultar ();
    List<Devolucion> listar();
    Devolucion consultarById(int id);
    List<Devolucion> consultarByLector(Lector lector);
    public Devolucion consultarLast();
}
