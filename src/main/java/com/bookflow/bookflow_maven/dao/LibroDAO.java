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
public interface LibroDAO {

    boolean insertar(Libro libro);

    boolean eliminar(int id);

    boolean actualizar(Libro libro);

    List<Libro> listar();
    boolean actualizarCopiasDisponible(Libro libro);
    
    Libro consultarById(int id);
    Libro consultarByTitulo(String titulo);
    Libro consultarByISBN(String isbn);
    List<Libro> consultarByEstanteId(int id);
    Libro consultarLast();
}
