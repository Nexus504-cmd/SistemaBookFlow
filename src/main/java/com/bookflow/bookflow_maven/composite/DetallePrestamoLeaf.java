/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite;

import com.bookflow.bookflow_maven.entidades.Detalle_prestamo;
import com.bookflow.bookflow_maven.entidades.Libro;
import com.bookflow.bookflow_maven.entidades.Prestamo;
import java.util.Date;

/**
 *
 * @author Arana
 */
public class DetallePrestamoLeaf extends Detalle_prestamo implements PrestamoComponent{

    public DetallePrestamoLeaf(int id, Libro libro, Prestamo prestamo, Date fecha_prestamo, Date fecha_limite, int cantidad_copias) {
        super(id, libro, prestamo, fecha_prestamo, fecha_limite, cantidad_copias);
    }

    @Override
    public PrestamoComponent mostrar() {
        System.out.println(this.toString());
        return this;

    }
    
}
