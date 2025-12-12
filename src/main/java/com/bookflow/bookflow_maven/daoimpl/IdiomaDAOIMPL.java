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
public class IdiomaDAOIMPL implements IdiomaDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Idioma idioma) {
        String sql = "INSERT INTO idioma (idioma) VALUES (?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idioma.getIdioma());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar idioma: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM idioma WHERE id_idioma = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar idioma: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Idioma idioma) {
        String sql = "UPDATE idioma SET idioma = ? WHERE id_idioma = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idioma.getIdioma());
            ps.setInt(2, idioma.getId());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar idioma: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Idioma> listar() {
        List<Idioma> lista = new ArrayList<>();
        String sql = "SELECT id_idioma, idioma FROM idioma";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Idioma i = new Idioma();
                i.setId(rs.getInt("id_idioma"));
                i.setIdioma(rs.getString("idioma"));
                lista.add(i);
            }

        } catch (Exception e) {
            System.out.println("Error al listar idiomas: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Idioma consultarById(int id) {
        String sql = "select * from idioma where id_idioma = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            Idioma idioma = new Idioma();

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idioma.setId(rs.getInt("id_idioma"));
                idioma.setIdioma(rs.getString("idioma"));
            }

            return idioma;

        } catch (Exception e) {
            System.out.println("Error al consultar por ID: " + e.getMessage());
        }

        return null;
    }

    @Override
    public Idioma consultarByIdioma(String idioma) {
        String sql = "select * from idioma where idioma = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idioma);
            Idioma obidioma = new Idioma();

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                obidioma.setId(rs.getInt("id_idioma"));
                obidioma.setIdioma(rs.getString("idioma"));
            }

            return obidioma;

        } catch (Exception e) {
            System.out.println("Error al consultar por ID: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean insertarIdiomaLibro(Libro libro, Idioma idioma, int cantidad) {
        String sql = "insert into libro_idioma (id_libro, id_idioma, cantidad) values (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, libro.getId());
            ps.setInt(2, idioma.getId());
            ps.setInt(3, cantidad);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar IdiomaLibro : " + e.getMessage());
            return false;
        }
    }

}
