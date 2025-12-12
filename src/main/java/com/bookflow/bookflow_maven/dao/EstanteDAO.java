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
public interface EstanteDAO {
    boolean insertar(Estante estante);
    boolean actualizar(Estante estante);
    boolean eliminar(int id);
    List<Estante> listar();
    Estante consultarById(int id);
    Estante consultarByEstante(String estante);
    List<Estante> consultarBySeccionId(int id);
}
