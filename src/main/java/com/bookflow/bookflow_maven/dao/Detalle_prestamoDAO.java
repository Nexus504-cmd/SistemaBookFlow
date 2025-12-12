/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.bookflow.bookflow_maven.dao;

import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;

/**
 *
 * @author Arana
 */
public interface Detalle_prestamoDAO {

    boolean insertar(Detalle_prestamo detalle_prestamo);

    boolean eliminar(int id);

    boolean actualizar(Detalle_prestamo detalle_prestamo);

    //boolean consultar ();
    //listar por id lector
    List<Detalle_prestamo> listar(Lector lector);
    Detalle_prestamo consultarById(int id);
    List<Detalle_prestamo> consultarById_Prestamo(Prestamo prestamo);
}
