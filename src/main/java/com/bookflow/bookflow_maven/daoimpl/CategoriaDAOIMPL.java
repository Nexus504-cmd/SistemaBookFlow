/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;

import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Arana
 */
public class CategoriaDAOIMPL implements CategoriaDAO {


    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Categoria categoria) {
        String sql = "INSERT INTO categoria (categoria) VALUES (?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getCategoria());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al insertar categoría: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al eliminar categoria: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Categoria categoria) {
        String sql = "UPDATE categoria SET categoria = ? WHERE id_categoria = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getCategoria());
            ps.setInt(2, categoria.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al actualizar categoria: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categoria categoria = new Categoria();

                categoria.setId(rs.getInt("id_categoria"));
                categoria.setCategoria(rs.getString("categoria"));

                lista.add(categoria);
            }

        } catch (Exception e) {
            System.err.println("Error al listar categorias: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Categoria consultarById(int id) {

        String sql = "select * from categoria where id_categoria = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            Categoria categoria = new Categoria();

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                categoria.setId(id);
                categoria.setCategoria(rs.getString("categoria"));
            }

            return categoria;


        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());

        }

        return null;



    }

    @Override
    public Categoria consultarByCategoria(String categoria) {

        String sql = "select * from  categoria where categoria = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,categoria);
            Categoria obcategoria = new Categoria();
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                obcategoria.setId(rs.getInt("id_categoria"));
                obcategoria.setCategoria(rs.getString("categoria"));
            }
            return obcategoria;

        }catch(Exception e){
            System.out.println("Error al consultar por Categoria: "+e.getMessage());
        }
        return null;


    }
}
