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
public interface IBibliotecario {
    
    //##Proceso de Prestamo --- Verificacion de Usuario -- Verifiacion de Sanciones
    public List<Sancion> verificacionUsuarioSancion(Lector lector);
    
     //##Proceso de Prestamo --- Creacion de Prestamos y asignacion de Detalles
    public void generarDetallePrestamos(Prestamo prestamo, Lector lector, Libro libro, Detalle_prestamo detalle_prestamo, int iterador);
    
    //##Proceso de Devolucion --- Verificacion de Usuario 
    public boolean verificarUsuario(Lector lector);
    
    
    
    



}
