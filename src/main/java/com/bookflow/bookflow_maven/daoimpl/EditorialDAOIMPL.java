/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;

import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import com.mysql.cj.jdbc.PreparedStatementWrapper;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;

/**
 *
 * @author Arana
 */
public class EditorialDAOIMPL implements EditorialDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Editorial editorial) {
        String sql = "INSERT INTO editorial (nombre) VALUES (?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, editorial.getNombre());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error insertar editorial: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM editorial WHERE id_editorial = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminar editorial: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Editorial editorial) {
        String sql = "UPDATE editorial SET nombre = ? WHERE id_editorial = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, editorial.getNombre());
            ps.setInt(2, editorial.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar editorial: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Editorial> listar() {

        List<Editorial> lista = new ArrayList<>();

        String sql = "SELECT * FROM editorial";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Editorial editorial = new Editorial();

                editorial.setId(rs.getInt("id_editorial"));
                editorial.setNombre(rs.getString("nombre"));

                lista.add(editorial);
            }

        } catch (Exception e) {
            System.out.println("Error listar editorial: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Editorial consultarById(int id) {
         String sql = "select * from editorial where id_editorial = ?";
         try(PreparedStatement ps = conn.prepareStatement(sql)){
             ps.setInt(1,id);

             ResultSet rs = ps.executeQuery();
             if (rs.next()) {
                 Editorial editorial = new Editorial();

                 editorial.setId(rs.getInt("id_editorial"));
                 editorial.setNombre(rs.getString("nombre"));

                 return editorial;
             }


         }catch(Exception e){
             System.out.println("Error al consultar por ID: "+e.getMessage());
         }

         return null;
    }

    @Override
    public Editorial consultarByNombre(String editorial) {
        String sql = "select * from editorial where nombre = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,editorial);
            ResultSet rs = ps.executeQuery();
            Editorial obeditorial = new Editorial();

            obeditorial.setId(rs.getInt("id_editorial"));
            obeditorial.setNombre(rs.getString("nombre"));

            return obeditorial;


        }catch(Exception e){
            System.out.println("Error al consultar por Nombre: "+e.getMessage());
        }

        return null;
    }
}

