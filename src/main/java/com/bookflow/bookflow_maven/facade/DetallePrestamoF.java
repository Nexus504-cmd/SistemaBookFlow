/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;

import com.bookflow.bookflow_maven.daoimpl.Detalle_prestamoDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Detalle_prestamo;
import com.bookflow.bookflow_maven.entidades.Libro;
import com.bookflow.bookflow_maven.entidades.Prestamo;

/**
 *
 * @author Arana
 */
public class DetallePrestamoF {

    Detalle_prestamoDAOIMPL detalle_prestamodaoimpl = new Detalle_prestamoDAOIMPL();

    public void generarDetalle(Prestamo prestamo, Libro libro, Detalle_prestamo detalle_prestamo) {

        if (prestamo != null) {
            Detalle_prestamo obdetalle_prestamo = new Detalle_prestamo();
            obdetalle_prestamo.setLibro(libro);
            obdetalle_prestamo.setPrestamo(prestamo);
            obdetalle_prestamo.setFecha_prestamo(detalle_prestamo.getFecha_prestamo());
            obdetalle_prestamo.setFecha_limite(detalle_prestamo.getFecha_limite());
            obdetalle_prestamo.setCantidad_copias(detalle_prestamo.getCantidad_copias());
            
            
            

            detalle_prestamodaoimpl.insertar(obdetalle_prestamo);
            
            
        }
        
      

    }


}
