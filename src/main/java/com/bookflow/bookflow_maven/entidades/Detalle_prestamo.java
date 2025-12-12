/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

import java.util.Date;

/**
 *
 * @author Arana
 */
public class Detalle_prestamo {
    private int id;
    private Libro libro;
    private Prestamo prestamo;
    private Date fecha_prestamo;
    private Date fecha_limite;
    private int cantidad_copias;

    public Detalle_prestamo() {
    }
    
    

    public Detalle_prestamo(int id, Libro libro, Prestamo prestamo, Date fecha_prestamo, Date fecha_limite, int cantidad_copias) {
        this.id = id;
        this.libro = libro;
        this.prestamo = prestamo;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_limite = fecha_limite;
        this.cantidad_copias = cantidad_copias;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }

    public Date getFecha_prestamo() {
        return fecha_prestamo;
    }

    public void setFecha_prestamo(Date fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public Date getFecha_limite() {
        return fecha_limite;
    }

    public void setFecha_limite(Date fecha_limite) {
        this.fecha_limite = fecha_limite;
    }

    public int getCantidad_copias() {
        return cantidad_copias;
    }

    public void setCantidad_copias(int cantidad_copias) {
        this.cantidad_copias = cantidad_copias;
    }

    @Override
    public String toString() {
        return "Detalle_prestamo: \n" +
                "id: " + id +
                " libro: " + libro.getId() +
                " prestamo: " + prestamo.getId() +
                " fecha_prestamo: " + fecha_prestamo +
                " fecha_limite: " + fecha_limite +
                " cantidad_copias: " + cantidad_copias;
    }
}
