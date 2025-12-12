/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;
import java.sql.*;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.dao.*;
import com.bookflow.bookflow_maven.conexion.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Arana
 */
public class AutorDAOIMPL implements AutorDAO{

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Autor autor) {
        String sql = "INSERT INTO autor (nombre, apellido, anio_nacimiento) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getApellido());
            ps.setDate(3, new java.sql.Date(autor.getAnio_nacimiento().getTime()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al insertar autor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM autor WHERE id_autor = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al eliminar autor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Autor autor) {
        String sql = "UPDATE autor SET nombre = ?, apellido = ?, anio_nacimiento = ? WHERE id_autor = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getApellido());
            ps.setDate(3, new java.sql.Date(autor.getAnio_nacimiento().getTime()));
            ps.setInt(4, autor.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al actualizar autor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Autor> listar() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autor";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Autor autor = new Autor();

                autor.setId(rs.getInt("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setApellido(rs.getString("apellido"));
                autor.setAnio_nacimiento(rs.getDate("anio_nacimiento"));

                lista.add(autor);
            }

        } catch (Exception e) {
            System.err.println("Error al listar autores: " + e.getMessage());
        }

        return lista;
    }


    @Override
    public Autor consultarById(int id){
        String sql = "select * from autor where id_autor = ? ";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            Autor autor = new Autor();
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                autor.setId(id);
                autor.setNombre(rs.getString("nombre"));
                autor.setApellido(rs.getString("apellido"));
                autor.setAnio_nacimiento(rs.getDate("anio_nacimiento"));
            }
            return autor;
        }catch(Exception e){
            System.out.println("Error al consultar por ID: "+e.getMessage());
        }
        return null;

    }
    @Override
    public Autor consultarByNombre(String nombre){
        String sql ="select * from autor where nombre = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            Autor autor = new Autor();
            ps.setString(1,nombre);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                autor.setId(rs.getInt("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setApellido(rs.getString("apellido"));
                autor.setAnio_nacimiento((rs.getDate("anio_nacimiento")));
            }
            return autor;

        }catch(Exception e){
            System.out.println("Error al consultar por Nombre: "+ e.getMessage());
        }

        return null;
    }

    @Override
    public List<Autor> consultarByLibro(Libro libro) {
        String sql = "select * from libro_autor where id_libro = ?";
        
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, libro.getId());
            ResultSet rs = ps.executeQuery();
            List<Autor> listaautor = new ArrayList<>();
            while(rs.next()){
                Autor autor = new Autor();
                autor.setId(rs.getInt(2));
                
                Autor autoradd = this.consultarById(autor.getId());
                listaautor.add(autoradd);
 
            }
            return listaautor;
        }catch(Exception e){
            System.out.println("Error al consultar Autores por ID Libro : "+ e.getMessage());
            return null;
        }
        
    }

    @Override
    public boolean insertarLibroAutor(Autor autor, Libro libro) {
        String sql = "insert libro_autor (id_autor,id_libro)values (?,?)";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,autor.getId());
            ps.setInt(2, libro.getId());
            
            return ps.executeUpdate()>0;
            
        }catch(Exception e){
            System.out.println("Error al insertar Libro - Autor: "+e.getMessage());
            return false;
        }
        

    }
    
    
    

}
