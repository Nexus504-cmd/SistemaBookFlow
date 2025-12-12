package com.bookflow.bookflow_maven.composite.devolucion;

import com.bookflow.bookflow_maven.daoimpl.DevolucionDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Devolucion;
import com.bookflow.bookflow_maven.entidades.Lector;

import java.util.ArrayList;
import java.util.List;

public class LectorCompositeD extends Lector implements DevolucionComponent{
    
    List<DevolucionComponent> listadevolucion = new ArrayList<>();
    DevolucionDAOIMPL devoluciondao = new DevolucionDAOIMPL();

    public LectorCompositeD(int id, String nombre, String apellido, String dni, String correo, String telefono, String contraseña) {
        super(id, nombre, apellido, dni, correo, telefono, contraseña);
    }

    @Override
    public DevolucionComponent mostrar() {
        System.out.println(this.toString());        
        return this;
    }

    public void agregarDevolucion(DevolucionComponent dc){
        
        //la devolucion ya debe tener al lector asociado
        devoluciondao.insertar((Devolucion) dc);
        Devolucion devolucion= devoluciondao.consultarLast();
        DevolucionComponent dclast = new DevolucionComposite(devolucion.getId(),devolucion.getLector(),devolucion.getTotal_libros());
        
        listadevolucion.add(dclast);
    }

    public List<DevolucionComponent> listar(){
        for (Devolucion d : devoluciondao.consultarByLector(this)){
            DevolucionComponent pc = new DevolucionComposite(d.getId(),d.getLector(),d.getTotal_libros());
            listadevolucion.add(pc);
        }
        return listadevolucion;
    }
}
