/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;

import com.bookflow.bookflow_maven.daoimpl.*;
import com.bookflow.bookflow_maven.entidades.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Arana
 */
public class DevolucionF {
    //instanciamos Detalle_prestamoDAOIMPL para validar la fecha limite

    Detalle_prestamoDAOIMPL detalle_prestamodaoimpl = new Detalle_prestamoDAOIMPL();

    //Instanciamos Detalle_devolucion y Devolucion para listado y ver devoluciones
    DevolucionDAOIMPL devoluciondaoimpl = new DevolucionDAOIMPL();
    Detalle_devolucionDAOIMPL detalle_devoluciondaoimpl = new Detalle_devolucionDAOIMPL();

    public List<Devolucion> listardevoluciones(Lector lector) {
        if (devoluciondaoimpl.consultarByLector(lector) == null) {
            System.out.println("Sin registros");
            return null;

        }

        return devoluciondaoimpl.consultarByLector(lector);
    }

    //##2 Metodo para el proceso de Devolucion ---Actividad validad fecha  
    public boolean verificarFechadevolucion(Detalle_prestamo detalle_prestamo) {

        Date fecha = new Date();
        //SimpleDateFormat formatofecha = new SimpleDateFormat("yyyy-MM-dd");

        if (detalle_prestamo.getFecha_limite().before(fecha)) {
            System.out.println("Fecha vencida");
            return false;

        } else {
            System.out.println("Fecha correcta");

        }
        return true;

    }

    ;
    public void registrarDevolucion(Detalle_devolucion detalle_devolucion) {
        if (detalle_devoluciondaoimpl.insertar(detalle_devolucion)) {
            System.out.println("Registro Correcto");
        } else {
            System.out.println("Registro No dado [Erroneo]");
        }
    }
;

}
