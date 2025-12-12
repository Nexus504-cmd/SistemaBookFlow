/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bookflow.bookflow_maven.vista.lector.prestamos;

import com.bookflow.bookflow_maven.vista.prestamo.opciones.*;
import com.bookflow.bookflow_maven.composite.DetallePrestamoLeaf;
import com.bookflow.bookflow_maven.composite.*;
import com.bookflow.bookflow_maven.composite.PrestamoComponent;
import com.bookflow.bookflow_maven.composite.PrestamoComposite;
import com.bookflow.bookflow_maven.dao.Detalle_prestamoDAO;
import com.bookflow.bookflow_maven.daoimpl.Detalle_prestamoDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.LectorDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.LibroDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.PrestamoDAOIMPL;
import javax.swing.JOptionPane;
import com.bookflow.bookflow_maven.entidades.Libro;
import com.bookflow.bookflow_maven.entidades.Prestamo;
import com.bookflow.bookflow_maven.entidades.Detalle_prestamo;
import com.bookflow.bookflow_maven.entidades.Lector;
import com.bookflow.bookflow_maven.vista.catalogo.form_info_libros;
import com.bookflow.bookflow_maven.vista.index_lector;
import java.awt.Color;
import java.awt.GridLayout;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.GroupLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class panel_detalle_prestamo extends javax.swing.JPanel {

// I. VARIABLES DE ESTADO Y DAO
    private Detalle_prestamoDAO detalleDAO = new Detalle_prestamoDAOIMPL();
    private LectorDAOIMPL lectordao = new LectorDAOIMPL();
    private LibroDAOIMPL librodao = new LibroDAOIMPL();
    private PrestamoDAOIMPL prestamodao = new PrestamoDAOIMPL();
    private int idDetalleSeleccionado = 0;
    List<PrestamoComponent> listaprestamos = null;
    index_lector vistalector;

    public panel_detalle_prestamo(index_lector vistalector) {
        this.vistalector = vistalector;

        initComponents();
        panellibros.setLayout(new GridLayout(0, 2));
        actualizarpanellibros();
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_edit_book = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtLibro = new javax.swing.JTextField();
        txt_FechaPrestamo = new javax.swing.JTextField();
        txtCopias = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtFechaLimite = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnañadirprestamos = new javax.swing.JButton();
        scrollpanellibros = new javax.swing.JScrollPane();
        panellibros = new javax.swing.JPanel();
        btngenerarprestamo1 = new javax.swing.JButton();

        panel_edit_book.setBackground(new java.awt.Color(255, 255, 255));
        panel_edit_book.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("fecha de Prestamo ");
        panel_edit_book.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("cantidad de copias  ");
        panel_edit_book.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Libro");
        panel_edit_book.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));
        panel_edit_book.add(txtLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 149, -1));
        panel_edit_book.add(txt_FechaPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 190, 120, -1));
        panel_edit_book.add(txtCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 300, 149, -1));

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 130, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("fecha limite ");
        panel_edit_book.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        txtFechaLimite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFechaLimiteActionPerformed(evt);
            }
        });
        panel_edit_book.add(txtFechaLimite, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 220, 120, -1));

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 160, -1));

        btnañadirprestamos.setText("Añadir");
        btnañadirprestamos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnañadirprestamosActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnañadirprestamos, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, 100, -1));

        panellibros.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panellibrosLayout = new javax.swing.GroupLayout(panellibros);
        panellibros.setLayout(panellibrosLayout);
        panellibrosLayout.setHorizontalGroup(
            panellibrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 928, Short.MAX_VALUE)
        );
        panellibrosLayout.setVerticalGroup(
            panellibrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 698, Short.MAX_VALUE)
        );

        scrollpanellibros.setViewportView(panellibros);

        panel_edit_book.add(scrollpanellibros, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 10, 600, 660));

        btngenerarprestamo1.setText("Generar Prestamo");
        btngenerarprestamo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngenerarprestamo1ActionPerformed(evt);
            }
        });
        panel_edit_book.add(btngenerarprestamo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 130, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_edit_book, javax.swing.GroupLayout.DEFAULT_SIZE, 1035, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_edit_book, javax.swing.GroupLayout.DEFAULT_SIZE, 751, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnañadirprestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnañadirprestamosActionPerformed
        if (listaprestamos == null) {
            JOptionPane.showMessageDialog(null, "Genere nuevo prestamo");
            return;

        }
        try {
            // TODO add your handling code here:

            PrestamoComposite pc = (PrestamoComposite) listaprestamos.get(listaprestamos.size() - 1);
            Libro libro = librodao.consultarByISBN(txtLibro.getText());
            Detalle_prestamo detalleprestamo = new Detalle_prestamo();
            detalleprestamo.setId(0);
            detalleprestamo.setLibro(libro);
            detalleprestamo.setPrestamo((Prestamo) listaprestamos.get(listaprestamos.size() - 1));//pasamos el ultimo prestamo
            java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("yyyy-MM-dd");
            String fechaPrestamoText = txt_FechaPrestamo.getText().trim();
            String fechaLimiteText = txtFechaLimite.getText().trim();
            detalleprestamo.setFecha_prestamo(formato.parse(fechaPrestamoText));
            detalleprestamo.setFecha_limite(formato.parse(fechaLimiteText));
            detalleprestamo.setCantidad_copias(Integer.parseInt(txtCopias.getText()));

            DetallePrestamoLeaf detalle_prestamo_leaf = new DetallePrestamoLeaf(
                    detalleprestamo.getId(),
                    detalleprestamo.getLibro(),
                    detalleprestamo.getPrestamo(),
                    detalleprestamo.getFecha_prestamo(),
                    detalleprestamo.getFecha_limite(),
                    detalleprestamo.getCantidad_copias()
            );
            pc.agregarDetalle(detalle_prestamo_leaf);
        } catch (ParseException ex) {
            Logger.getLogger(panel_detalle_prestamo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnañadirprestamosActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        listaprestamos = null;
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void txtFechaLimiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaLimiteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaLimiteActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed

    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btngenerarprestamo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngenerarprestamo1ActionPerformed
        // TODO add your handling code here:
        Lector lector = vistalector.getLector();
        System.out.println(lector.toString());
        if (lector == null) {
            JOptionPane.showMessageDialog(null, "Cliente Inválido");
            return;
        }
        Prestamo prestamo = new Prestamo(0, lector, 0);

        LectorComposite lectorcomposite = new LectorComposite(lector.getId(), "", "", "", "", "", "");
        //Generamos un PrestamoComposite y le pasamos los datos de prestamo
        PrestamoComposite pc1 = new PrestamoComposite(prestamo.getId(), prestamo.getLector(), prestamo.getTotal_libros());
        lectorcomposite.agregarPrestamo(pc1); //aqui ya se hace la insercion y busqueda del elemento en baseD
        listaprestamos = lectorcomposite.listar();
        setearFechaPrestamo();
        setearFechaLimite();
    }//GEN-LAST:event_btngenerarprestamo1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnañadirprestamos;
    private javax.swing.JButton btngenerarprestamo;
    private javax.swing.JButton btngenerarprestamo1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel panel_edit_book;
    private javax.swing.JPanel panellibros;
    private javax.swing.JScrollPane scrollpanellibros;
    private javax.swing.JTextField txtCopias;
    private javax.swing.JTextField txtFechaLimite;
    private javax.swing.JTextField txtLibro;
    private javax.swing.JTextField txt_FechaPrestamo;
    // End of variables declaration//GEN-END:variables
    private void setearFechaPrestamo() {
        Date date = new Date();
        SimpleDateFormat spd = new SimpleDateFormat("yyyy-MM-dd");
        this.txt_FechaPrestamo.setText(spd.format(date));
    }

    private void setearFechaLimite() {
        LocalDate fecha = LocalDate.now();
        LocalDate fechalimite = fecha.plusDays(14);
        this.txtFechaLimite.setText(String.valueOf(fechalimite.format(DateTimeFormatter.ISO_DATE)));
    }

    private List<Libro> listarObjetolibros() {
        LibroDAOIMPL librodaoimpl = new LibroDAOIMPL();
        List<Libro> listalibros = librodaoimpl.listar();
        return listalibros;
    }

    private List<String> listarlibros() {
        LibroDAOIMPL librodaoimpl = new LibroDAOIMPL();
        List<Libro> listalibros = librodaoimpl.listar();
        List<String> lista = new ArrayList<>();
        for (Libro libro : listalibros) {
            lista.add(libro.getTitulo());

        }
        return lista;
    }

    private void actualizarpanellibros() {
        panellibros.removeAll();
        Icon imagen = new ImageIcon("");

        for (Libro libro : listarObjetolibros()) {
            JPanel panel = crearPanelLibro(libro, imagen);
            panellibros.add(panel);
        }

        panellibros.revalidate();
        panellibros.repaint();
    }

    private JPanel crearPanelLibro(Libro libro, Icon imagen) {

        JLabel lblImagen = new JLabel(imagen);
        JLabel lblTitulo = new JLabel(libro.getTitulo());
        JButton btnVer = new JButton("Ver más");

        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);

        btnVer.addActionListener(e -> {
            this.txtLibro.setText(libro.getIsbn());
            System.out.println(libro.getTitulo());
            form_info_libros info = new form_info_libros(libro);
            info.setEnabled(true);
            info.setVisible(true);
            info.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        });

        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        panel.setBackground(Color.white);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lblImagen, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblTitulo, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVer, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addComponent(lblImagen)
                        .addComponent(lblTitulo)
                        .addComponent(btnVer)
        );

        return panel;
    }

}
