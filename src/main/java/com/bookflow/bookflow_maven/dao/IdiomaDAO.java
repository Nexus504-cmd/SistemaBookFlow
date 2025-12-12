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
public interface IdiomaDAO {
         boolean insertar (Idioma idioma);
         boolean insertarIdiomaLibro (Libro libro, Idioma idioma, int cantidad);
    boolean eliminar (int id);
    boolean actualizar (Idioma idioma);
    //boolean consultar ();
    List<Idioma> listar();
    Idioma consultarById(int id);
    Idioma consultarByIdioma(String idioma);
    
}
