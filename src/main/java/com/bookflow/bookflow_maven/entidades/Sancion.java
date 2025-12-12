/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

/**
 *
 * @author Arana
 */
public class Sancion {
    private int id;
    private Lector lector;
    private Detalle_prestamo detalle_prestamo;
    private Detalle_devolucion detalle_devolucion;
    private boolean activo;

    public Sancion() {
    }
    
    

    public Sancion(int id, Lector lector, Detalle_prestamo detalle_prestamo, Detalle_devolucion detalle_devolucion, boolean activo) {
        this.id = id;
        this.lector = lector;
        this.detalle_prestamo = detalle_prestamo;
        this.detalle_devolucion = detalle_devolucion;
        this.activo = activo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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

    public Detalle_prestamo getDetalle_prestamo() {
        return detalle_prestamo;
    }

    public void setDetalle_prestamo(Detalle_prestamo detalle_prestamo) {
        this.detalle_prestamo = detalle_prestamo;
    }

    public Detalle_devolucion getDetalle_devolucion() {
        return detalle_devolucion;
    }

    public void setDetalle_devolucion(Detalle_devolucion detalle_devolucion) {
        this.detalle_devolucion = detalle_devolucion;
    }
    
    
    
    
    
    
    
    
    
}
