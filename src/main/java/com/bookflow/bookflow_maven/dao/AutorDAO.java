/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.bookflow.bookflow_maven.dao;

import com.bookflow.bookflow_maven.entidades.*;
import java.util.List;


/**
 *
 * @author Arana
 */
public interface AutorDAO {
    
    boolean insertar (Autor autor);
    boolean insertarLibroAutor (Autor autor, Libro libro);

    boolean eliminar (int id);


    boolean actualizar (Autor autor);

    List<Autor> listar();

    Autor consultarById (int id);

    Autor consultarByNombre(String nombre);
    
    List<Autor> consultarByLibro(Libro libro);
    
}
