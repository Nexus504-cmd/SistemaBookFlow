/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;
import com.bookflow.bookflow_maven.entidades.*;
import java.util.List;
/**
 *
 * @author Arana
 */
public class BibliotecarioFacade implements IBibliotecario {

    private LectorF lectorf;
    private DevolucionF devolucionf;
    private PrestamoF prestamof;
    private DetallePrestamoF detallepretamof;
    private LibroF librof;
    private SancionF  sancionf;

    public BibliotecarioFacade() {
        this.lectorf =  new LectorF();
        this.devolucionf = new DevolucionF();
        this.librof = new LibroF();
        this.sancionf = new SancionF();
        this.prestamof = new PrestamoF();
        this.detallepretamof = new DetallePrestamoF();
    }



    
    //##Verificacion de Usuario para listar sanciones activas
    @Override
    public List<Sancion> verificacionUsuarioSancion(Lector lector) {
        if (lectorf.validarCliente(lector)) {
            return sancionf.listarSancionesActivas(lector);
            
        }
        
        return null;
    
    }

    @Override
    public void generarDetallePrestamos(Prestamo prestamo, Lector lector, Libro libro, Detalle_prestamo detalle_prestamo, int iterador) {
        //para generarles desde la vista y pasarle en este metodo luego ----------Prestamo prestamo = prestamof.generarPrestamo(lector);
        for (int i = 0; i < iterador; i++) {
            detallepretamof.generarDetalle(prestamo, libro, detalle_prestamo);
            
        }
    }

    
    @Override
    public boolean verificarUsuario(Lector lector) {
        return lectorf.validarCliente(lector);
        
    }



}
