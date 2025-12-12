/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;

import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;

import java.util.ArrayList;
import java.util.List;

import java.sql.*;

/**
 *
 * @author Arana
 */
public class Detalle_prestamoDAOIMPL implements Detalle_prestamoDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Detalle_prestamo dp) {
        String sql = "INSERT INTO detalle_prestamo (id_libro, id_prestamo, fecha_prestamo, fecha_limite, cantidad_copias) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dp.getLibro().getId());
            ps.setInt(2, dp.getPrestamo().getId());
            ps.setDate(3, new java.sql.Date(dp.getFecha_prestamo().getTime()));
            ps.setDate(4, new java.sql.Date(dp.getFecha_limite().getTime()));
            ps.setInt(5, dp.getCantidad_copias());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error insertar Detalle_prestamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM detalle_prestamo WHERE id_detalle_prestamo = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminar Detalle_prestamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Detalle_prestamo dp) {
        String sql = "UPDATE detalle_prestamo SET id_libro=?, id_prestamo=?, fecha_prestamo=?, fecha_limite=?, cantidad_copias=? "
                + "WHERE id_detalle_prestamo=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, dp.getLibro().getId());
            ps.setInt(2, dp.getPrestamo().getId());
            ps.setDate(3, new java.sql.Date(dp.getFecha_prestamo().getTime()));
            ps.setDate(4, new java.sql.Date(dp.getFecha_limite().getTime()));
            ps.setInt(5, dp.getCantidad_copias());
            ps.setInt(6, dp.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar Detalle_prestamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Detalle_prestamo> listar(Lector lector) {
        List<Detalle_prestamo> lista = new ArrayList<>();

        String sql = "SELECT dp.id_detalle_prestamo, dp.id_libro, dp.id_prestamo, dp.fecha_prestamo, "
                + "dp.fecha_limite, dp.cantidad_copias "
                + "FROM detalle_prestamo AS dp "
                + "INNER JOIN prestamo AS p ON p.id_prestamo = dp.id_prestamo "
                + "WHERE p.id_lector = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            // FALTA ESTO → lo agregamos
            ps.setInt(1, lector.getId());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Detalle_prestamo dp = new Detalle_prestamo();

                    dp.setId(rs.getInt("id_detalle_prestamo"));

                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id_libro"));
                    dp.setLibro(libro);

                    Prestamo prestamo = new Prestamo();
                    prestamo.setId(rs.getInt("id_prestamo"));
                    dp.setPrestamo(prestamo);

                    dp.setFecha_prestamo(rs.getDate("fecha_prestamo"));
                    dp.setFecha_limite(rs.getDate("fecha_limite"));
                    dp.setCantidad_copias(rs.getInt("cantidad_copias"));

                    lista.add(dp);
                }
            }

        } catch (Exception e) {
            System.out.println("Error listar Detalle_prestamo: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Detalle_prestamo consultarById(int id) {
        String sql = "select * from detalle_prestamo where id_detalle_prestamo= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            Detalle_prestamo det = new Detalle_prestamo();
            Libro libro = new Libro();
            Prestamo prestamo = new Prestamo();

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                det.setId(rs.getInt("id_detalle_prestamo"));
                libro.setId(rs.getInt("id_libro"));
                det.setLibro(libro);
                prestamo.setId(rs.getInt("id_prestamo"));
                det.setPrestamo(prestamo);
                det.setFecha_prestamo(rs.getDate("fecha_prestamo"));
                det.setFecha_limite(rs.getDate("fecha_limite"));
                det.setCantidad_copias(rs.getInt("cantidad_copias"));

            }

            return det;

        } catch (Exception e) {
            System.out.println("Error al consultar el detalle de prestamo: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Detalle_prestamo> consultarById_Prestamo(Prestamo prestamo) {
        List<Detalle_prestamo> listadet = new ArrayList<>();
        String sql = "select * from detalle_prestamo where id_prestamo= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, prestamo.getId());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Libro libro = new Libro();
                Detalle_prestamo dp = new Detalle_prestamo();
                dp.setId(rs.getInt("id_detalle_prestamo"));
                libro.setId(rs.getInt("id_libro"));
                dp.setLibro(libro);
                dp.setPrestamo(prestamo);
                dp.setFecha_prestamo(rs.getDate("fecha_prestamo"));
                dp.setFecha_limite(rs.getDate("fecha_limite"));
                dp.setCantidad_copias(rs.getInt("cantidad_copias"));

                listadet.add(dp);

            }

            return listadet;

        } catch (Exception e) {
            System.out.println("Error al consultar Detalle de prestamo: " + e.getMessage());
        }
        return null;
    }

}
