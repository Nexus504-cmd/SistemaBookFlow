/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.daoimpl;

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
public class LibroDAOIMPL implements LibroDAO {

    Connection conn = ConexionSingleton.getInstancia().getConexion();

    @Override
    public boolean insertar(Libro libro) {
        String sql = "INSERT INTO libro (titulo, fecha_publicacion, id_editorial, isbn, id_categoria, "
                + "copias_total, copias_disponible, num_paginas, descripcion, id_estante) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setDate(2, (Date) libro.getFecha_publicacion());
            ps.setInt(3, libro.getEditorial().getId());
            ps.setString(4, libro.getIsbn());
            ps.setInt(5, libro.getCategoria().getId());
            ps.setInt(6, libro.getCopias_total());
            ps.setInt(7, libro.getCopias_disponible());
            ps.setInt(8, libro.getNum_paginas());
            ps.setString(9, libro.getDescripcion());
            ps.setInt(10, libro.getEstante().getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error insertar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM libro WHERE id_libro = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Libro libro) {
        String sql = "UPDATE libro SET titulo=?, fecha_publicacion=?, id_editorial=?, isbn=?, id_categoria=?, "
                + "copias_total=?, copias_disponible=?, num_paginas=?, descripcion=?, id_estante=? "
                + "WHERE id_libro = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setDate(2, (Date) libro.getFecha_publicacion());
            ps.setInt(3, libro.getEditorial().getId());
            ps.setString(4, libro.getIsbn());
            ps.setInt(5, libro.getCategoria().getId());
            ps.setInt(6, libro.getCopias_total());
            ps.setInt(7, libro.getCopias_disponible());
            ps.setInt(8, libro.getNum_paginas());
            ps.setString(9, libro.getDescripcion());
            ps.setInt(10, libro.getEstante().getId());
            ps.setInt(11, libro.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libro";

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Libro libro = new Libro();

                libro.setId(rs.getInt("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setFecha_publicacion(rs.getDate("fecha_publicacion"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setCopias_total(rs.getInt("copias_total"));
                libro.setCopias_disponible(rs.getInt("copias_disponible"));
                libro.setNum_paginas(rs.getInt("num_paginas"));
                libro.setDescripcion(rs.getString("descripcion"));

                Editorial editorial = new Editorial();
                editorial.setId(rs.getInt("id_editorial"));
                libro.setEditorial(editorial);

                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id_categoria"));
                libro.setCategoria(categoria);

                Estante estante = new Estante();
                estante.setId(rs.getInt("id_estante"));
                libro.setEstante(estante);

                lista.add(libro);
            }

        } catch (Exception e) {
            System.out.println("Error listar libros: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public boolean actualizarCopiasDisponible(Libro libro) {
        String sql = "UPDATE libro SET copias_disponible = ? WHERE id_libro = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, libro.getCopias_disponible());
            ps.setInt(2, libro.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizar copias disponible: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Libro consultarById(int id) {

        String sql = "select * from libro where id_libro= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            Libro libro = null;
            if (rs.next()) {
                libro = new Libro();
                Editorial edit = new Editorial();
                Categoria categ = new Categoria();
                Estante estan = new Estante();
                libro.setId(rs.getInt("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setFecha_publicacion(rs.getDate("fecha_publicacion"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setCopias_total(rs.getInt("copias_total"));
                libro.setCopias_disponible(rs.getInt("copias_disponible"));
                libro.setNum_paginas(rs.getInt("num_paginas"));
                libro.setDescripcion(rs.getString("descripcion"));

                edit.setId(rs.getInt("id_editorial"));
                libro.setEditorial(edit);

                categ.setId(rs.getInt("id_categoria"));
                libro.setCategoria(categ);

                estan.setId(rs.getInt("id_estante"));
                libro.setEstante(estan);

            }
            return libro;

        } catch (Exception e) {
            System.out.println("Error al consultar el libro: " + e.getMessage());
        }

        return null;
    }

    @Override
    public Libro consultarByTitulo(String titulo) {
        Libro libro = new Libro();
        Editorial edit = new Editorial();
        Categoria categ = new Categoria();
        Estante estan = new Estante();
        String sql = "select * from libro where titulo= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ResultSet rs = ps.executeQuery();

            libro.setId(rs.getInt("id_libro"));
            libro.setTitulo(rs.getString("titulo"));
            libro.setFecha_publicacion(rs.getDate("fecha_publicacion"));
            libro.setIsbn(rs.getString("isbn"));
            libro.setCopias_total(rs.getInt("copias_total"));
            libro.setCopias_disponible(rs.getInt("copias_disponible"));
            libro.setNum_paginas(rs.getInt("num_paginas"));
            libro.setDescripcion(rs.getString("descripcion"));

            edit.setId(rs.getInt("id_editorial"));
            libro.setEditorial(edit);

            categ.setId(rs.getInt("id_categoria"));
            libro.setCategoria(categ);

            estan.setId(rs.getInt("id_estante"));
            libro.setEstante(estan);

        } catch (Exception e) {
            System.out.println("Error al consultar el libro: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Libro> consultarByEstanteId(int id) {
        String sql = "select * from libro where id_estante = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            List<Libro> listalibro = new ArrayList<>();
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Editorial editorial = new Editorial();
                editorial.setId(rs.getInt(4));
                Estante estante = new Estante();
                estante.setId(rs.getInt(11));
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt(6));

                Libro libro = new Libro(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDate(3),
                        editorial,
                        rs.getString(5),
                        categoria,
                        rs.getInt(7),
                        rs.getInt(8),
                        rs.getInt(9),
                        estante,
                        rs.getString(10)
                );

                listalibro.add(libro);

            }

            return listalibro;

        } catch (Exception e) {
            System.out.println("Error al Obtener Libro por Estante ID: " + e.getMessage());
            return null;
        }

    }

    @Override
    public Libro consultarByISBN(String isbn) {
        String sql = "select * from libro where isbn = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            Libro libro = new Libro();
            Editorial edit = new Editorial();
            Categoria categ = new Categoria();
            Estante estan = new Estante();
            if (rs.next()) {

                libro.setId(rs.getInt("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setFecha_publicacion(rs.getDate("fecha_publicacion"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setCopias_total(rs.getInt("copias_total"));
                libro.setCopias_disponible(rs.getInt("copias_disponible"));
                libro.setNum_paginas(rs.getInt("num_paginas"));
                libro.setDescripcion(rs.getString("descripcion"));

                edit.setId(rs.getInt("id_editorial"));
                libro.setEditorial(edit);

                categ.setId(rs.getInt("id_categoria"));
                libro.setCategoria(categ);

                estan.setId(rs.getInt("id_estante"));
                libro.setEstante(estan);

            }

            return libro;
        } catch (Exception e) {
            System.out.println("Error al consultar por ISBN: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Libro consultarLast() {
        String sql = "select * from libro order by id_libro desc limit 1";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            Libro libro = new Libro();
            if (rs.next()) {
                
                Categoria categoria = new Categoria();
                Editorial editorial = new Editorial();
                Estante estante = new Estante();
                libro.setId(rs.getInt(1));
                libro.setTitulo(rs.getString(2));
                libro.setFecha_publicacion(rs.getDate(3));
                editorial.setId(rs.getInt(4));
                libro.setEditorial(editorial);
                libro.setIsbn(rs.getString(5));
                categoria.setId(6);
                libro.setCategoria(categoria);
                libro.setCopias_total(rs.getInt(7));
                libro.setCopias_disponible(rs.getInt(8));
                libro.setNum_paginas(rs.getInt(9));
                libro.setDescripcion(rs.getString(10));
                estante.setId(rs.getInt(11));
                libro.setEstante(estante);
                
            }
            return libro;
            
        }catch(Exception e){
            System.out.println("Error al consultar el ultimo registro Insertado : "+e.getMessage());
            return null;
        }
    }
}
