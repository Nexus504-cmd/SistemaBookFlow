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
public interface LectorDAO {

    boolean insertar(Lector lector);

    boolean eliminar(int id);

    boolean actualizar(Lector lector);

    boolean consultarporDNI(String dni);

    boolean consultarporTelefono(String telefono);

    boolean consultarporCorreo(String correo);

    List<Lector> listar();

    Lector consultarById(int id);

    Lector consultarByDNI(String dni);

}
