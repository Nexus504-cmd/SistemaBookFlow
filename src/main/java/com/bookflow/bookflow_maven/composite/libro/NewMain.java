/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.bookflow.bookflow_maven.composite.libro;

import com.bookflow.bookflow_maven.daoimpl.SeccionDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Seccion;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Arana
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SeccionDAOIMPL secciondao = new SeccionDAOIMPL();

        List<BibliotecaComponent> listaSecciones = new ArrayList<>();

        for (Seccion s : secciondao.listar()) {
            SeccionComposite comp = new SeccionComposite(
                    s.getId(),
                    s.getSeccion()
            );
            comp.actualizarlista();
            listaSecciones.add(comp);
        }

        for (BibliotecaComponent c : listaSecciones) {
            c.mostrar();;
        }
    }

}
