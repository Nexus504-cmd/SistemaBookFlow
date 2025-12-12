/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bookflow.bookflow_maven.conexion;


import java.sql.*;
import javax.swing.JOptionPane;

/** 
 * 
 * 
 * @author Arana
 */
public class ConexionSingleton {
    
    private Connection conexion;
    //Autor autor;
    //autor = new Autor();

    private static ConexionSingleton instancia;
    
    private static String url ="jdbc:mysql://localhost:3306/Biblioteca?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "root";
    //Realizamos la creacion de la conexion a la BD con DriverManager en el constructor privado de la clase
    private ConexionSingleton (){
        try{
            conexion = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion Establecida");
            
        }catch(SQLException ex){
            System.out.println(ex.getMessage());
            System.out.println("Conexion No establecida");
            
        }
    }
    
    //Validamos si existe una instancia con anterioridad de la clase ConexionSingleton
    public static ConexionSingleton getInstancia(){
        //Si no esta se crea
        if (instancia == null){
            instancia = new ConexionSingleton();
            System.out.println("Instancia Creada");
          //si esta se crea  
        } return instancia;
    }
    //metodo para llamar al atributo de conexion y hacerle uso
    public Connection getConexion() {
        return conexion;
    }
    //forma de usarlo: 
    //Connection conn = ConexionSingleton.getInstancia().getConexion();
    
    
    
}
