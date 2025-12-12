/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.facade;

import com.bookflow.bookflow_maven.daoimpl.PrestamoDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Lector;
import com.bookflow.bookflow_maven.entidades.Prestamo;

/**
 *
 * @author Arana
 */
public class PrestamoF {
    
    PrestamoDAOIMPL prestamodaoimpl = new PrestamoDAOIMPL();
    
    public Prestamo generarPrestamo(Lector lector){
	Prestamo obprestamo = new Prestamo();
	obprestamo.setLector(lector);
	obprestamo.setTotal_libros(0);
	prestamodaoimpl.insertar(obprestamo);

	return obprestamo;

}

    
    
}
