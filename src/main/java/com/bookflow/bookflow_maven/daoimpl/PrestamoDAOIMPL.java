/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import java.sql.*;

/**
 *
 * @author Arana
 */
public class PrestamoDAOIMPL implements PrestamoDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Prestamo prestamo) {
        String sql = "INSERT INTO prestamo (id_lector, total_libros) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, prestamo.getLector().getId());  // lector.getId()
            ps.setInt(2, prestamo.getTotal_libros());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM prestamo WHERE id_prestamo = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Prestamo prestamo) {
        String sql = "UPDATE prestamo SET id_lector = ?, total_libros = ? WHERE id_prestamo = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, prestamo.getLector().getId());
            ps.setInt(2, prestamo.getTotal_libros());
            ps.setInt(3, prestamo.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Prestamo> listar() {
        List<Prestamo> lista = new ArrayList<>();

        String sql = "SELECT id_prestamo, id_lector, total_libros FROM prestamo";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Prestamo p = new Prestamo();
                p.setId(rs.getInt("id_prestamo"));

                // Si usas objeto Lector:
                Lector lector = new Lector();
                lector.setId(rs.getInt("id_lector"));
                p.setLector(lector);

                p.setTotal_libros(rs.getInt("total_libros"));

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Prestamo consultarById(int id) {
        String sql = "select * from prestamo where id_prestamo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            Lector lector = new Lector();
            Prestamo prestamo = new Prestamo();
            ResultSet rs = ps.executeQuery();

            lector.setId(rs.getInt("id_lector"));
            prestamo.setLector(lector);
            prestamo.setId(rs.getInt("id_prestamo"));
            prestamo.setTotal_libros(rs.getInt("total_libros"));

            return prestamo;

        } catch (Exception e) {
            System.out.println("Error al consultar por ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Prestamo> consultarByLector(Lector lector) {
        String sql = "select * from prestamo where id_lector= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            List<Prestamo> listaprestamos = new ArrayList<>();

            ps.setInt(1, lector.getId());

            Prestamo prestamo = null;
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                prestamo =  new Prestamo();
                lector.setId(rs.getInt("id_lector"));
                prestamo.setLector(lector);
                prestamo.setId(rs.getInt("id_prestamo"));
                prestamo.setTotal_libros(rs.getInt("total_libros"));

                listaprestamos.add(prestamo);
            }

            return listaprestamos;

        } catch (Exception e) {
            System.out.println("Error al consultar por lector: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Prestamo consultarLast() {
        String sql = "select * from prestamo order by id_prestamo desc limit 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            Prestamo prestamo = new Prestamo();
            if (rs.next()) {
                
                Lector lector = new Lector();
                lector.setId(rs.getInt(2));
                prestamo.setId(rs.getInt(1));
                prestamo.setLector(lector);
                prestamo.setTotal_libros(rs.getInt(3));

                

            }
            return prestamo;
        } catch (Exception e) {
            System.out.println("Error al Capturar el ultimo registro insertado: " + e.getMessage());
            return null;
        }
    }
}
