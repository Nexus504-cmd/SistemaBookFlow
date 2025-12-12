/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite.libro;

import com.bookflow.bookflow_maven.daoimpl.LibroDAOIMPL;
import java.util.ArrayList;
import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;

/**
 *
 * @author Arana
 */
public class EstanteComposite extends Estante implements BibliotecaComponent {
    
    LibroDAOIMPL librodao = new LibroDAOIMPL();

    public EstanteComposite(int id, Seccion seccion, String estante) {
        super(id, seccion, estante);
    }
    
    

    List <BibliotecaComponent> libros = new ArrayList<>();

    
    
    @Override
    public void mostrar() {
        actualizarlista();
        System.out.println(this.toString());
        for(BibliotecaComponent ob: libros){
            
            System.out.println(" --->");
            ob.mostrar();
        }
        
    }
    
    public List<BibliotecaComponent> devolverLista(){
        return libros;
    }
    //jala los objetos desde la bd y los almacena en la lista
    public void actualizarlista(){
        for (Libro lib : librodao.consultarByEstanteId(this.getId())) {
            Libroleaf libl = new Libroleaf(
                    lib.getId(),
                    lib.getTitulo(),
                    lib.getFecha_publicacion(),
                    lib.getEditorial(),
                    lib.getIsbn(),
                    
                    lib.getCategoria(),
                    lib.getCopias_total(),
                    lib.getCopias_disponible(),
                    lib.getNum_paginas(),
                    lib.getEstante(),
                    lib.getDescripcion()
            );
            
            libros.add(libl);
            
        }

    }
    public boolean agregar(BibliotecaComponent objecto) {
        if(libros.add(objecto)) return true;
        return false;
    }


    public boolean quitar(BibliotecaComponent objecto) {
        return libros.remove(objecto);
        
    }

    public List<BibliotecaComponent> getLibros() {
        return libros;
    }

    public void setLibros(List<BibliotecaComponent> libros) {
        this.libros = libros;
    }
    
    



}
