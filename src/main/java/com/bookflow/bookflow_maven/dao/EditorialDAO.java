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
public interface EditorialDAO {
         boolean insertar (Editorial editorial);
    boolean eliminar (int id);
    boolean actualizar (Editorial editorial);
    //boolean consultar ();
    List<Editorial> listar();
    Editorial consultarById(int id);
    Editorial consultarByNombre(String editorial);
}
