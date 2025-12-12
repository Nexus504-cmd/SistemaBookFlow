/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;
import java.sql.*;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;

/**
 *
 * @author Arana
 */
public class DevolucionDAOIMPL implements DevolucionDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Devolucion devolucion) {

        String sql = "INSERT INTO devolucion (id_lector, total_libros) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, devolucion.getLector().getId());
            ps.setInt(2, devolucion.getTotal_libros());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error insertar devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM devolucion WHERE id_devolucion = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminar devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Devolucion devolucion) {

        String sql = "UPDATE devolucion SET id_lector=?, total_libros=? WHERE id_devolucion=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, devolucion.getLector().getId());
            ps.setInt(2, devolucion.getTotal_libros());
            ps.setInt(3, devolucion.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar devolucion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Devolucion> listar() {

        List<Devolucion> lista = new ArrayList<>();

        String sql = "SELECT * FROM devolucion";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Devolucion d = new Devolucion();

                d.setId(rs.getInt("id_devolucion"));

                // Cargar solo el ID del lector
                Lector lector = new Lector();
                lector.setId(rs.getInt("id_lector"));
                d.setLector(lector);

                d.setTotal_libros(rs.getInt("total_libros"));

                lista.add(d);
            }

        } catch (Exception e) {
            System.out.println("Error listar devolucion: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Devolucion consultarById(int id) {
        String sql = "select * form devolucion where id_devolucion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            Devolucion devolucion = new Devolucion();
            Lector lector = new Lector();


            while(rs.next()){
                devolucion.setId(rs.getInt("id_devolucion"));
                lector.setId(rs.getInt("id_lector"));
                devolucion.setLector(lector);
                devolucion.setTotal_libros(rs.getInt("total_libros"));
            }

            return devolucion;



        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());
        }

        return null;
    }

    @Override
    public List<Devolucion> consultarByLector(Lector lector) {
        String sql = "select * from devolucion where id_lector = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,lector.getId());

            ResultSet rs = ps.executeQuery();
            
            List<Devolucion> listadevolucion = new ArrayList<>();

            while(rs.next()){
                Devolucion devolucion = new Devolucion();
                devolucion.setId(rs.getInt("id_devolucion"));
                devolucion.setLector(lector);
                devolucion.setTotal_libros(rs.getInt("total_libros"));

                listadevolucion.add(devolucion);
            }

            return listadevolucion;
        }catch(Exception e){
            System.out.println("Error al consultar por Lector: "+e.getMessage());
        }
        return null;
    }
    
    @Override
    public Devolucion consultarLast() {
        String sql = "select * from devolucion order by id_devolucion desc limit 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            Devolucion devolucion = new Devolucion();
            if (rs.next()) {
                
                Lector lector = new Lector();
                lector.setId(rs.getInt("id_lector"));
                devolucion.setId(rs.getInt("id_devolucion"));
                devolucion.setLector(lector);
                devolucion.setTotal_libros(rs.getInt("total_libros"));

            }
            return devolucion;
            
        } catch (Exception e) {
            System.out.println("Error al Capturar el ultimo registro insertado: " + e.getMessage());
            return null;
        }
    }
}