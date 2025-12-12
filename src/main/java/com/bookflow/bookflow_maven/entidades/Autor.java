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
public class Autor {
    private int id;
    private String nombre;
    private String apellido;
    private Date anio_nacimiento;

    public Autor() {
    }
    
    

    public Autor(int id, String nombre, String apellido, Date anio_nacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.anio_nacimiento = anio_nacimiento;
    }

    public Date getAnio_nacimiento() {
        return anio_nacimiento;
    }

    public void setAnio_nacimiento(Date anio_nacimiento) {
        this.anio_nacimiento = anio_nacimiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    
    
}
