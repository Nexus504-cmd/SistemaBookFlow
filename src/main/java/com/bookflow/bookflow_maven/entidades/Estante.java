/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

/**
 *
 * @author Arana
 */
public class Estante {
    private int id;
    private Seccion seccion;
    private String estante;

    public Estante() {
    }
    
    

    public Estante(int id, Seccion seccion, String estante) {
        this.id = id;
        this.seccion = seccion;
        this.estante = estante;
    }

    public String getEstante() {
        return estante;
    }

    public void setEstante(String estante) {
        this.estante = estante;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Seccion getSeccion() {
        return seccion;
    }

    public void setSeccion(Seccion seccion) {
        this.seccion = seccion;
    }

    @Override
    public String toString() {
        return "Estante{" + "id=" + id + ", seccion=" + seccion + ", estante=" + estante + '}';
    }
    
    
    
    
    
    
    
}
