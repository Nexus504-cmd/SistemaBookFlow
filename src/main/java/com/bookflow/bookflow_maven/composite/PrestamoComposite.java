/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.composite;

import com.bookflow.bookflow_maven.daoimpl.Detalle_prestamoDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.PrestamoDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Detalle_prestamo;
import com.bookflow.bookflow_maven.entidades.Lector;
import com.bookflow.bookflow_maven.entidades.Prestamo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Arana
 */
public class PrestamoComposite extends Prestamo implements PrestamoComponent {
    List<PrestamoComponent> listadetalle = new ArrayList<>();
    Detalle_prestamoDAOIMPL detalledao = new Detalle_prestamoDAOIMPL();
    PrestamoDAOIMPL prestamodao = new PrestamoDAOIMPL();

    public PrestamoComposite(int id, Lector lector, int total_libros) {
        super(id, lector, total_libros);
    }
    
    
    @Override
    public PrestamoComponent mostrar() {
        System.out.println(this.toString());
        return this;
        
    }
    
    public void agregarDetalle(PrestamoComponent pc){
        listadetalle.add(pc);
        this.setTotal_libros(this.getTotal_libros()+1);
        prestamodao.actualizar((Prestamo)this);
        detalledao.insertar((Detalle_prestamo) pc);
        
    }

    public List<PrestamoComponent> listar(){
        for (Detalle_prestamo dp : detalledao.consultarById_Prestamo(this)){
            DetallePrestamoLeaf dpl = new DetallePrestamoLeaf(dp.getId(), dp.getLibro(),dp.getPrestamo(),
                    dp.getFecha_prestamo(),dp.getFecha_limite(),dp.getCantidad_copias());

            listadetalle.add(dpl);
        }
        
        return listadetalle;
    }
    
    
}
