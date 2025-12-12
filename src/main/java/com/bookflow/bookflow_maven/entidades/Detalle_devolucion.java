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
public class Detalle_devolucion {
    private int id;
    private Detalle_prestamo d_prestamo;
    private Libro libro;
    private Devolucion devolucion;
    private Date fecha_devolucion;
    private String estado;

    public Detalle_devolucion() {
    }

    public Detalle_devolucion(int id, Detalle_prestamo d_prestamo, Libro libro, Devolucion devolucion, Date fecha_devolucion, String estado) {
        this.id = id;
        this.d_prestamo = d_prestamo;
        this.libro = libro;
        this.devolucion = devolucion;
        this.fecha_devolucion = fecha_devolucion;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Detalle_prestamo getD_prestamo() {
        return d_prestamo;
    }

    public void setD_prestamo(Detalle_prestamo d_prestamo) {
        this.d_prestamo = d_prestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Devolucion getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(Devolucion devolucion) {
        this.devolucion = devolucion;
    }

    public Date getFecha_devolucion() {
        return fecha_devolucion;
    }

    public void setFecha_devolucion(Date fecha_devolucion) {
        this.fecha_devolucion = fecha_devolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    

    
}
