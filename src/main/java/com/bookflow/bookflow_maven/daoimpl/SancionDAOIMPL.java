/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;

/**
 *
 * @author Arana
 */
public class SancionDAOIMPL implements SancionDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Sancion sancion) {
        String sql = "INSERT INTO sancion (id_lector, id_detalle_prestamo, id_detalle_devolucion, activo) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sancion.getLector().getId());
            ps.setInt(2, sancion.getDetalle_prestamo().getId());
            ps.setInt(3, sancion.getDetalle_devolucion().getId());
            ps.setBoolean(4, sancion.isActivo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al insertar sancion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM sancion WHERE id_sancion = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al eliminar sancion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Sancion sancion) {
        String sql = "UPDATE sancion SET id_lector = ?, id_detalle_prestamo = ?, id_detalle_devolucion = ?, activo = ? WHERE id_sancion = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sancion.getLector().getId());
            ps.setInt(2, sancion.getDetalle_prestamo().getId());
            ps.setInt(3, sancion.getDetalle_devolucion().getId());
            ps.setBoolean(4, sancion.isActivo());
            ps.setInt(5, sancion.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al actualizar sancion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Sancion> listar() {
        List<Sancion> lista = new ArrayList<>();
        String sql = "SELECT * FROM sancion";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sancion sancion = new Sancion();
                sancion.setId(rs.getInt("id_sancion"));

            
                Lector lector = new Lector();
                lector.setId(rs.getInt("id_lector"));
                sancion.setLector(lector);

                Detalle_prestamo detPre = new Detalle_prestamo();
                detPre.setId(rs.getInt("id_detalle_prestamo"));
                sancion.setDetalle_prestamo(detPre);

         
                Detalle_devolucion detDev = new Detalle_devolucion();
                detDev.setId(rs.getInt("id_detalle_devolucion"));
                sancion.setDetalle_devolucion(detDev);

                sancion.setActivo(rs.getBoolean("activo"));

                lista.add(sancion);
            }

        } catch (Exception e) {
            System.err.println("Error al listar sanciones: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Sancion consultarById(int id) {
        String sql ="select * from sancion id_sancion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            Lector lector = new Lector();
            Detalle_prestamo detalle_prestamo = new Detalle_prestamo();
            Detalle_devolucion detalle_devolucion = new Detalle_devolucion();
            Sancion sancion = new Sancion();

            ResultSet rs = ps.executeQuery();
            sancion.setId(rs.getInt("id_sancion"));
            lector.setId(rs.getInt("id_lector"));
            sancion.setLector(lector);
            detalle_prestamo.setId(rs.getInt("id_detalle_prestamo"));
            detalle_devolucion.setId(rs.getInt("id_detalle_devolucion"));
            sancion.setDetalle_devolucion(detalle_devolucion);
            sancion.setDetalle_prestamo(detalle_prestamo);
            sancion.setActivo(rs.getBoolean("activo"));

            return sancion;



        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());
        }

        return null;
    }

    @Override
    public List<Sancion> consultarByLector(Lector lector) {
        String sql ="select * from sancion where id_lector = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, lector.getId());
            List<Sancion> listasancion = new ArrayList<>();
            Detalle_prestamo detalle_prestamo = new Detalle_prestamo();
            Detalle_devolucion detalle_devolucion = new Detalle_devolucion();
            Sancion sancion = new Sancion();

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                sancion.setId(rs.getInt("id_sancion"));
                lector.setId(rs.getInt("id_lector"));
                sancion.setLector(lector);
                detalle_prestamo.setId(rs.getInt("id_detalle_prestamo"));
                detalle_devolucion.setId(rs.getInt("id_detalle_devolucion"));
                sancion.setDetalle_devolucion(detalle_devolucion);
                sancion.setDetalle_prestamo(detalle_prestamo);
                sancion.setActivo(rs.getBoolean("activo"));
                listasancion.add(sancion);
            }

            return listasancion;



        }catch(Exception e){
            System.out.println("Error al consultar por Lector: "+e.getMessage());
        }

        return null;

    }
}
