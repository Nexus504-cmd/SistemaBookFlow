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
public class LectorDAOIMPL implements LectorDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Lector lector) {
        String sql = "INSERT INTO lector (nombre, apellido, dni, telefono, correo) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lector.getNombre());
            ps.setString(2, lector.getApellido());
            ps.setString(3, lector.getDni());
            ps.setString(4, lector.getTelefono());
            ps.setString(5, lector.getCorreo());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar lector: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM lector WHERE id_lector = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar lector: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Lector lector) {
        String sql = "UPDATE lector SET nombre = ?, apellido = ?, dni = ?, telefono = ?, correo = ? WHERE id_lector = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lector.getNombre());
            ps.setString(2, lector.getApellido());
            ps.setString(3, lector.getDni());
            ps.setString(4, lector.getTelefono());
            ps.setString(5, lector.getCorreo());
            ps.setInt(6, lector.getId());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar lector: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Lector> listar() {
        List<Lector> lista = new ArrayList<>();
        String sql = "SELECT id_lector, nombre, apellido, dni, telefono, correo FROM lector";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Lector lector = new Lector();
                lector.setId(rs.getInt("id_lector"));
                lector.setNombre(rs.getString("nombre"));
                lector.setApellido(rs.getString("apellido"));
                lector.setDni(rs.getString("dni"));
                lector.setTelefono(rs.getString("telefono"));
                lector.setCorreo(rs.getString("correo"));

                lista.add(lector);
            }

        } catch (Exception e) {
            System.out.println("Error al listar lectores: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Lector consultarById(int id) {
        String sql = "SELECT * FROM lector WHERE id_lector = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            Lector lector = new Lector();

            lector.setId(rs.getInt("id_lector"));
            lector.setDni(rs.getString("dni"));
            lector.setApellido(rs.getString("apellido"));
            lector.setNombre(rs.getString("nombre"));
            lector.setTelefono(rs.getString("telefono"));
            lector.setCorreo(rs.getString("correo"));
            lector.setContraseña(rs.getString("contraseña"));

            return lector;

        } catch (Exception e) {
            System.out.println("Error al consultar lector por DNI: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean consultarporDNI(String dni) {
        String sql = "SELECT COUNT(*) FROM lector WHERE dni = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // true si existe
            }

        } catch (Exception e) {
            System.out.println("Error al consultar lector por DNI: " + e.getMessage());
        }

        return false;
    }

    @Override
    public Lector consultarByDNI(String dni) {
        String sql = "SELECT * FROM lector WHERE dni = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            Lector lector = null;
            if (rs.next()) {
                lector= new Lector();
                lector.setId(rs.getInt("id_lector"));
                lector.setDni(rs.getString("dni"));
                lector.setApellido(rs.getString("apellido"));
                lector.setNombre(rs.getString("nombre"));
                lector.setTelefono(rs.getString("telefono"));
                lector.setCorreo(rs.getString("correo"));
                lector.setContraseña(rs.getString("contrasea"));
            }

            return lector;

        } catch (Exception e) {
            System.out.println("Error al consultar lector por DNI: " + e.getMessage());
            return null;
        }

        
    }
    
        @Override
    public boolean consultarporTelefono(String telefono) {
        String sql = "SELECT COUNT(*) FROM lector WHERE telefono = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, telefono);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // true si existe
            }

        } catch (Exception e) {
            System.out.println("Error al consultar lector por Telefono: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean consultarporCorreo(String correo) {
        String sql = "SELECT COUNT(*) FROM lector WHERE correo = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // true si existe
            }

        } catch (Exception e) {
            System.out.println("Error al consultar lector por Correo: " + e.getMessage());
        }

        return false;
    }
}
