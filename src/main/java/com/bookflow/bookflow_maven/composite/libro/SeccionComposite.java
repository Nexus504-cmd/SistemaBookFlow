/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite.libro;

import com.bookflow.bookflow_maven.daoimpl.EstanteDAOIMPL;
import java.util.ArrayList;
import java.util.List;

import com.bookflow.bookflow_maven.entidades.*;

/**
 *
 * @author Arana
 */
public class SeccionComposite extends Seccion implements BibliotecaComponent {

    public SeccionComposite(int id, String seccion) {
        super(id, seccion);
    }
    EstanteDAOIMPL estantedao = new EstanteDAOIMPL();

    List<BibliotecaComponent> estantes = new ArrayList<>();

    @Override
    public void mostrar() {
        
        actualizarlista();
        System.out.println(this.toString());
        for (BibliotecaComponent ob : estantes) {
            
            System.out.println(" -->");
            ob.mostrar();
        }
    }
    
    public List<BibliotecaComponent> devolverLista(){
        return estantes;
    };

    public void actualizarlista() {
        for(Estante e: estantedao.consultarBySeccionId(this.getId())){
            EstanteComposite ec = new EstanteComposite(e.getId(),e.getSeccion(),e.getEstante());
            estantes.add(ec);
        }
    }

    public boolean agregar(BibliotecaComponent objecto) {
        if (estantes.add(objecto)) {
            return true;
        }
        return false;
    }

    public boolean quitar(BibliotecaComponent objecto) {
        if (estantes.remove(objecto)) {
            return true;
        }
        return false;
    }

    public List<BibliotecaComponent> getEstantes() {
        return estantes;
    }

    public void setEstantes(List<BibliotecaComponent> estantes) {
        this.estantes = estantes;
    }
    
    

}
