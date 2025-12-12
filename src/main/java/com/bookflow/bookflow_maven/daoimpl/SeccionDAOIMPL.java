package com.bookflow.bookflow_maven.daoimpl;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;

public class SeccionDAOIMPL implements SeccionDAO{

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Seccion seccion) {
        String sql = "INSERT INTO seccion (seccion) VALUES (?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, seccion.getSeccion());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al insertar seccion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM seccion WHERE id_seccion = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al eliminar seccion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Seccion seccion) {
        String sql = "UPDATE seccion SET seccion = ? WHERE id_seccion = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, seccion.getSeccion());
            ps.setInt(2, seccion.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al actualizar seccion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Seccion> listar() {
        List<Seccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM seccion";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Seccion seccion = new Seccion();

                seccion.setId(rs.getInt("id_seccion"));
                seccion.setSeccion(rs.getString("seccion"));

                lista.add(seccion);
            }

        } catch (Exception e) {
            System.err.println("Error al listar seccion: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Seccion consultarById(int id) {
        String sql = "select * from seccion where id_seccion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            Seccion seccion = new Seccion();

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                seccion.setId(id);
                seccion.setSeccion(rs.getString("seccion"));
            }

            return seccion;


        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());

        }

        return null;
    }

    @Override
    public Seccion consultarBySeccion(String seccion) {
        String sql = "select * from seccion where seccion = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,seccion);
            Seccion obseccion = new Seccion();
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                obseccion.setId(rs.getInt("id_seccion"));
                obseccion.setSeccion(rs.getString("seccion"));
            }
            return obseccion;

        }catch(Exception e){
            System.out.println("Error al consultar por Seccion: "+e.getMessage());
        }
        return null;
    }
}
