/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.entidades;

import java.util.Date;

/**
 *
 * @author Arana
 */
public class Libro {
    private int id;
    private String titulo;
    private Date fecha_publicacion;
    private Editorial editorial;
    private String isbn;
    private Categoria categoria;
    private int copias_total;
    private int copias_disponible;
    private int num_paginas;
    private Estante estante;
    private String descripcion;

    public Libro() {
    }
    
    

    public Libro(int id, String titulo, Date fecha_publicacion, Editorial editorial, String isbn, Categoria categoria, int copias_total, int copias_disponible, int num_paginas, Estante estante, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.fecha_publicacion = fecha_publicacion;
        this.editorial = editorial;
        this.isbn = isbn;
        this.categoria = categoria;
        this.copias_total = copias_total;
        this.copias_disponible = copias_disponible;
        this.num_paginas = num_paginas;
        this.estante = estante;
        this.descripcion = descripcion;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Date getFecha_publicacion() {
        return fecha_publicacion;
    }

    public void setFecha_publicacion(Date fecha_publicacion) {
        this.fecha_publicacion = fecha_publicacion;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getCopias_total() {
        return copias_total;
    }

    public void setCopias_total(int copias_total) {
        this.copias_total = copias_total;
    }

    public int getCopias_disponible() {
        return copias_disponible;
    }

    public void setCopias_disponible(int copias_disponible) {
        this.copias_disponible = copias_disponible;
    }

    public int getNum_paginas() {
        return num_paginas;
    }

    public void setNum_paginas(int num_paginas) {
        this.num_paginas = num_paginas;
    }

    public Estante getEstante() {
        return estante;
    }

    public void setEstante(Estante estante) {
        this.estante = estante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Libro{" + "id=" + id + ", titulo=" + titulo + ", fecha_publicacion=" + fecha_publicacion + ", editorial=" + editorial + ", isbn=" + isbn + ", categoria=" + categoria + ", copias_total=" + copias_total + ", copias_disponible=" + copias_disponible + ", num_paginas=" + num_paginas + ", estante=" + estante + ", descripcion=" + descripcion + '}';
    }
    
    
    
    
    
}
