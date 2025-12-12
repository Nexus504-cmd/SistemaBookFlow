/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

/**
 *
 * @author Arana
 */
public class Seccion {
    private int id;
    private String seccion;

    public Seccion(int id, String seccion) {
        this.id = id;
        this.seccion = seccion;
    }

    public Seccion() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    @Override
    public String toString() {
        return "Seccion{" + "id=" + id + ", seccion=" + seccion + '}';
    }
    
    
    
    
    
}
