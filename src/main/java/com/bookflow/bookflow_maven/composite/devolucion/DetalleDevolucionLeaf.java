package com.bookflow.bookflow_maven.composite.devolucion;

import com.bookflow.bookflow_maven.entidades.Detalle_devolucion;
import com.bookflow.bookflow_maven.entidades.Detalle_prestamo;
import com.bookflow.bookflow_maven.entidades.Devolucion;
import com.bookflow.bookflow_maven.entidades.Libro;

import java.util.Date;

public class DetalleDevolucionLeaf extends Detalle_devolucion implements DevolucionComponent{

    public DetalleDevolucionLeaf(int id, Detalle_prestamo d_prestamo, Libro libro, Devolucion devolucion, Date fecha_devolucion, String estado) {
        super(id, d_prestamo, libro, devolucion, fecha_devolucion, estado);
    }


    @Override
    public DevolucionComponent mostrar() {
        System.out.println(this.toString());
        return this;
    }
}
