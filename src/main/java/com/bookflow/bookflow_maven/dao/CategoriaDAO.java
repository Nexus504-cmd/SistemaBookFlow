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
public interface CategoriaDAO {
     boolean insertar (Categoria categoria);
    boolean eliminar (int id);
    boolean actualizar (Categoria categoria);
    //boolean consultar ();
    List<Categoria> listar();
    Categoria consultarById(int id);
    Categoria consultarByCategoria(String categoria);
    
}
