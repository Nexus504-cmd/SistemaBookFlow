/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite.libro;


import com.bookflow.bookflow_maven.entidades.*;
import java.util.Date;

/**
 *
 * @author Arana
 */
public class Libroleaf extends Libro implements BibliotecaComponent {

    public Libroleaf(int id, String titulo, Date fecha_publicacion, Editorial editorial, String isbn, Categoria categoria, int copias_total, int copias_disponible, int num_paginas, Estante estante, String descripcion) {
        super(id, titulo, fecha_publicacion, editorial, isbn, categoria, copias_total, copias_disponible, num_paginas, estante, descripcion);
    }
    
    
    
    @Override
    public void mostrar() {
        System.out.println(this.toString());
    }

    
    




}
