/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.bookflow.bookflow_maven.dao;

import java.util.List;

import com.bookflow.bookflow_maven.entidades.*;

/**
 * @author Arana
 */
public interface SancionDAO {

    boolean insertar(Sancion sancion);

    boolean eliminar(int id);

    boolean actualizar(Sancion sancion);

    List<Sancion> listar();

    Sancion consultarById(int id);

    List<Sancion> consultarByLector(Lector lector);

}
