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
public class EstanteDAOIMPL implements EstanteDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Estante estante) {
        String sql = "insert into estante(id_estante, id_seccion, estante) values (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, estante.getId());
            ps.setInt(2, estante.getSeccion().getId());
            ps.setString(3, estante.getEstante());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al insertar Estante: " + e.getMessage());
            return false;

        }
    }

    @Override
    public boolean actualizar(Estante estante) {
        String sql = "update estante set id_seccion = ?, estante = ? where id_estante = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, estante.getSeccion().getId());
            ps.setString(2, estante.getEstante());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {

            System.err.println("Error al actualizar Estante: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "delete from estante where id_estante = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al eliminar Estante :" + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Estante> listar() {
        List<Estante> listEst = new ArrayList<>();
        String sql = "select * from estante";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Estante est = new Estante();
                Seccion secc = new Seccion();
                est.setId(rs.getInt("id_estante"));
                secc.setId(rs.getInt("id_seccion"));
                est.setSeccion(secc);
                est.setEstante(rs.getString("estante"));
                listEst.add(est);
            }
            return listEst;

        } catch (Exception e) {
            System.out.println("Error al listar estante: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Estante consultarById(int id) {
        String sql = "select * from estante where id_estante= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Estante est = new Estante();
                Seccion secc = new Seccion();

                est.setId(rs.getInt("id_estante"));
                secc.setId(rs.getInt("id_seccion"));
                est.setSeccion(secc);
                est.setEstante(rs.getString("estante"));
                return est;
            }

        } catch (Exception e) {
            System.out.println("Error al listar estante: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Estante consultarByEstante(String estante) {
        String sql = "select * from estante where estante= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estante);
            ResultSet rs = ps.executeQuery();
            Estante est = new Estante();
            Seccion secc = new Seccion();

            est.setId(rs.getInt("id_estante"));
            secc.setId(rs.getInt("id_seccion"));
            est.setSeccion(secc);
            est.setEstante(rs.getString("estante"));
            return est;

        } catch (Exception e) {
            System.out.println("Error al listar estante: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Estante> consultarBySeccionId(int id) {
        String sql = "select * from estante where id_seccion = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            List<Estante> listaestante = new ArrayList<>();
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Seccion seccion = new Seccion();
                seccion.setId(rs.getInt(2));
                Estante estante = new Estante(
                        rs.getInt(1),
                        seccion,
                        rs.getString(3)
                );

                listaestante.add(estante);
            }

            return listaestante;

        } catch (Exception e) {
            System.out.println("Error al consultar por Seccion ID: " + e.getMessage());
            return null;
        }
    }

}
