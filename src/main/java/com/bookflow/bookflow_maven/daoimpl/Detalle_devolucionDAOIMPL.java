/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;
import java.sql.*;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;

/**
 *
 * @author Arana
 */

public class Detalle_devolucionDAOIMPL implements Detalle_devolucionDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Detalle_devolucion d) {
        String sql = "INSERT INTO detalle_devolucion (id_libro, id_devolucion, fecha_devolucion, estado, id_detalle_prestamo) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, d.getLibro().getId());
            ps.setInt(2, d.getDevolucion().getId());
            ps.setDate(3, new java.sql.Date(d.getFecha_devolucion().getTime()));
            ps.setString(4, d.getEstado());
            ps.setInt(5, d.getD_prestamo().getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error insertar Detalle_devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM detalle_devolucion WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminar Detalle_devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Detalle_devolucion d) {
        String sql = "UPDATE detalle_devolucion SET id_libro=?, id_devolucion=?, fecha_devolucion=?, estado=?, id_detalle_prestamo = ? "
                   + "WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, d.getLibro().getId());
            ps.setInt(2, d.getDevolucion().getId());
            ps.setDate(3, new java.sql.Date(d.getFecha_devolucion().getTime()));
            ps.setString(4, d.getEstado());
            ps.setInt(5, d.getId());
            ps.setInt(5, d.getD_prestamo().getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar Detalle_devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Detalle_devolucion> listar() {

        List<Detalle_devolucion> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalle_devolucion";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Detalle_devolucion d = new Detalle_devolucion();
                d.setId(rs.getInt("id_detalle_devolucion"));

                Detalle_prestamo dp = new Detalle_prestamo();
                dp.setId(rs.getInt("id_detalle_prestamo"));
                d.setD_prestamo(dp);
                
                Libro libro = new Libro();
                libro.setId(rs.getInt("id_libro"));
                d.setLibro(libro);

                Devolucion dev = new Devolucion();
                dev.setId(rs.getInt("id_devolucion"));
                d.setDevolucion(dev);

                d.setFecha_devolucion(rs.getDate("fecha_devolucion"));
                d.setEstado(rs.getString("estado"));

                lista.add(d);
            }

        } catch (Exception e) {
            System.out.println("Error listar Detalle_devolucion: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Detalle_devolucion consultarById(int id) {
        String sql = "select * from detalle_devolucion where id_detalle_devolucion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            Detalle_prestamo detalle_prestamo = new Detalle_prestamo();
            Detalle_devolucion detalle_devolucion = new Detalle_devolucion();
            Libro libro = new Libro();
            Devolucion devolucion = new Devolucion();
            while(rs.next()){
                
                
                detalle_devolucion.setId(rs.getInt("id_detalle_devolucion"));
                libro.setId(rs.getInt("id_libro"));
                devolucion.setId(rs.getInt("id_devolucion"));
                detalle_prestamo.setId(rs.getInt("id_detalle_prestamo"));
                detalle_devolucion.setD_prestamo(detalle_prestamo);
                detalle_devolucion.setLibro(libro);
                detalle_devolucion.setDevolucion(devolucion);
                detalle_devolucion.setFecha_devolucion(rs.getDate("fecha_devolucion"));
                detalle_devolucion.setEstado(rs.getString("estado"));


            }

            return detalle_devolucion;
        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());
        }

        return null;

    }

    @Override
    public List<Detalle_devolucion> consultarById_Devolucion(Devolucion devolucion) {
        String sql = "select * from detalle_devolucion where id_devolucion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,devolucion.getId());
            Detalle_devolucion detalle_devolucion = null;
            Detalle_prestamo detalle_prestamo = null;
            
            List<Detalle_devolucion> listadetalledevolucion = new ArrayList<>();

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                detalle_devolucion = new Detalle_devolucion();
                detalle_prestamo  = new Detalle_prestamo();
                Libro libro = new Libro();
                
                detalle_prestamo.setId(rs.getInt("id_detalle_prestamo"));
                detalle_devolucion.setD_prestamo(detalle_prestamo);
                
                detalle_devolucion.setId(rs.getInt("id_detalle_devolucion"));
                libro.setId(rs.getInt("id_libro"));
                detalle_devolucion.setLibro(libro);
                detalle_devolucion.setDevolucion(devolucion);
                detalle_devolucion.setFecha_devolucion(rs.getDate("fecha_devolucion"));
                detalle_devolucion.setEstado(rs.getString(("estado")));
                listadetalledevolucion.add(detalle_devolucion);

            }

            return listadetalledevolucion;

        }catch(Exception e){
            System.out.println("Error al consultar Detalle de devolución: "+e.getMessage());
        }

        return null;
    }
}
