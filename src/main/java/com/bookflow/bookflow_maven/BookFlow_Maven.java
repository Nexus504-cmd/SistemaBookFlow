/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.bookflow.bookflow_maven;

import com.bookflow.bookflow_maven.vista.index;
import com.bookflow.bookflow_maven.vista.index_lector;
import com.bookflow.bookflow_maven.vista.login_registro.Login;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JFrame;

/**
 *
 * @author Arana
 */
public class BookFlow_Maven {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        Login inicio = new Login();
        inicio.setEnabled(true);
        inicio.setVisible(true);
        inicio.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        System.out.println("Hello World!");
    }
}
