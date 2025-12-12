package com.bookflow.bookflow_maven.composite.devolucion;

import com.bookflow.bookflow_maven.daoimpl.Detalle_devolucionDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.DevolucionDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Detalle_devolucion;
import com.bookflow.bookflow_maven.entidades.Devolucion;
import com.bookflow.bookflow_maven.entidades.Lector;

import java.util.ArrayList;
import java.util.List;

public class DevolucionComposite extends Devolucion implements DevolucionComponent {
    List<DevolucionComponent> listadetalle = new ArrayList<>();
    Detalle_devolucionDAOIMPL detalledao = new Detalle_devolucionDAOIMPL();
    DevolucionDAOIMPL devoluciondao= new DevolucionDAOIMPL();

    public DevolucionComposite(int id, Lector lector, int total_libros) {
        super(id, lector, total_libros);
    }


    @Override
    public DevolucionComponent mostrar() {
        System.out.println(this.toString());
        return this;
    }

    public void agregarDetalle(DevolucionComponent pc){
        listadetalle.add(pc);
        this.setTotal_libros(this.getTotal_libros()+1);
        devoluciondao.actualizar((Devolucion)this);
        detalledao.insertar((Detalle_devolucion) pc);

    }

    public List<DevolucionComponent> listar(){
        for (Detalle_devolucion dd : detalledao.consultarById_Devolucion(this)){
            DetalleDevolucionLeaf ddl = new DetalleDevolucionLeaf(dd.getId(),dd.getD_prestamo(), dd.getLibro(),dd.getDevolucion(),
                    dd.getFecha_devolucion(),dd.getEstado());

            listadetalle.add(ddl);
        }
        return listadetalle;
    }
}
