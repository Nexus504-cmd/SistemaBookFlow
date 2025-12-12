/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

/**
 *
 * @author Arana
 */
public class Devolucion {
    int id;
    Lector lector;
    int total_libros;

    public Devolucion() {
    }
    
    

    public Devolucion(int id, Lector lector, int total_libros) {
        this.id = id;
        this.lector = lector;
        this.total_libros = total_libros;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Lector getLector() {
        return lector;
    }

    public void setLector(Lector lector) {
        this.lector = lector;
    }

    public int getTotal_libros() {
        return total_libros;
    }

    public void setTotal_libros(int total_libros) {
        this.total_libros = total_libros;
    }
    
    
    
}
