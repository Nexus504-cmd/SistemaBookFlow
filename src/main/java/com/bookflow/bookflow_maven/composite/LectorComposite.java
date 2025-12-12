/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite;

import com.bookflow.bookflow_maven.daoimpl.PrestamoDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Lector;
import com.bookflow.bookflow_maven.entidades.Prestamo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Arana
 */
public class LectorComposite extends Lector implements PrestamoComponent{

    List<PrestamoComponent> listaprestamo = new ArrayList<>();
    PrestamoDAOIMPL prestamodao = new PrestamoDAOIMPL();

    public LectorComposite(int id, String nombre, String apellido, String dni, String correo, String telefono, String contraseña) {
        super(id, nombre, apellido, dni, correo, telefono, contraseña);
    }

    @Override
    public PrestamoComponent mostrar() {
        System.out.println(this.toString());
        return this;
    }
    
    public void agregarPrestamo(PrestamoComponent pc){
        
        //el prestamo ya debe tener al lector asociado
        prestamodao.insertar((Prestamo) pc);
        Prestamo prestamo = prestamodao.consultarLast();
        PrestamoComponent pclast = new PrestamoComposite(prestamo.getId(),prestamo.getLector(),prestamo.getTotal_libros());
        
        
        listaprestamo.add(pclast);
    }

    public List<PrestamoComponent> listar(){
        for (Prestamo p : prestamodao.consultarByLector(this)){
            PrestamoComposite pc = new PrestamoComposite(p.getId(),p.getLector(),p.getTotal_libros());
            listaprestamo.add(pc);
        }
        
        return listaprestamo;
    }

}
