/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bookflow.bookflow_maven.vista.prestamo.opciones;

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
import java.text.ParseException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;

public class panel_detalle_prestamo extends javax.swing.JPanel {
    Detalle_prestamo obdetalle;
    Lector oblector;

// I. VARIABLES DE ESTADO Y DAO
    private Detalle_prestamoDAO detalleDAO = new Detalle_prestamoDAOIMPL();
    private LectorDAOIMPL lectordao = new LectorDAOIMPL();
    private LibroDAOIMPL librodao = new LibroDAOIMPL();
    private PrestamoDAOIMPL prestamodao = new PrestamoDAOIMPL();
    private int idDetalleSeleccionado = 0;
    List<PrestamoComponent> listaprestamos = null;
    List<Detalle_prestamo> listadetalles = null;

    public panel_detalle_prestamo() {
        initComponents();
    }

    private void limpiarCampos() {
        txtDni.setText("");

        txt_FechaPrestamo.setText("");
        txtFechaLimite.setText("");
        txtLibro.setText("");
        txtCopias.setText("");
        idDetalleSeleccionado = 0;
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_edit_book = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDatos = new javax.swing.JTable();
        txtDni = new javax.swing.JTextField();
        txtLibro = new javax.swing.JTextField();
        txt_FechaPrestamo = new javax.swing.JTextField();
        txtCopias = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtFechaLimite = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnvalidarlector = new javax.swing.JButton();
        btnvalidarlector1 = new javax.swing.JButton();
        btnañadirprestamos = new javax.swing.JButton();
        btngenerarprestamo = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();

        panel_edit_book.setBackground(new java.awt.Color(255, 255, 255));
        panel_edit_book.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Detalles de Prestamo ");
        panel_edit_book.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 17, 244, 42));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("DNI");
        panel_edit_book.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, 28));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("fecha de Prestamo ");
        panel_edit_book.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 143, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("cantidad de copias  ");
        panel_edit_book.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(434, 197, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Libro");
        panel_edit_book.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 140, -1, -1));

        tablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id_prestamo", "nombre ", "apellido", "Dni", "libro", "copias", "Fecha prestamo", "Fecha Limite"
            }
        ));
        tablaDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaDatos);

        panel_edit_book.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 294, 933, 435));

        txtDni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDniActionPerformed(evt);
            }
        });
        panel_edit_book.add(txtDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 122, -1));
        panel_edit_book.add(txtLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(594, 143, 149, -1));
        panel_edit_book.add(txt_FechaPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, 120, -1));
        panel_edit_book.add(txtCopias, new org.netbeans.lib.awtextra.AbsoluteConstraints(594, 197, 149, -1));

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 259, 130, -1));

        jLabel6.setText("fecha limite ");
        panel_edit_book.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 200, -1, -1));

        txtFechaLimite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFechaLimiteActionPerformed(evt);
            }
        });
        panel_edit_book.add(txtFechaLimite, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, 120, -1));

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 260, 121, -1));

        btnvalidarlector.setText("Ver Libros");
        panel_edit_book.add(btnvalidarlector, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 140, -1, -1));

        btnvalidarlector1.setText("Validar");
        btnvalidarlector1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvalidarlector1ActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnvalidarlector1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 90, -1, -1));

        btnañadirprestamos.setText("Añadir");
        btnañadirprestamos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnañadirprestamosActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnañadirprestamos, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 260, 100, -1));

        btngenerarprestamo.setText("Generar Prestamo");
        btngenerarprestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngenerarprestamoActionPerformed(evt);
            }
        });
        panel_edit_book.add(btngenerarprestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 90, -1, -1));

        btneliminar.setText("Eliminar");
        btneliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btneliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, 100, -1));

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


    private void txtDniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDniActionPerformed

    private void txtFechaLimiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaLimiteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaLimiteActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        listaprestamos = null;

    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();

    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnvalidarlector1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvalidarlector1ActionPerformed
        // TODO add your handling code here:
        oblector = lectordao.consultarByDNI(txtDni.getText());
        if (oblector == null) {
            JOptionPane.showMessageDialog(null, "Cliente no Registrado");
            System.out.println("Vacio");
            return;
            
        }else{
            //AgregarValidaciones de Sanciones etc
            listarDetalles();
        }
    }//GEN-LAST:event_btnvalidarlector1ActionPerformed

    private void btngenerarprestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngenerarprestamoActionPerformed
        // TODO add your handling code here:
        Lector lector = lectordao.consultarByDNI(txtDni.getText());
        if (lector == null) {
            JOptionPane.showMessageDialog(null,"Cliente Inválido");
            return;
        }
        Prestamo prestamo = new Prestamo(0, lector, 0);

        LectorComposite lectorcomposite = new LectorComposite(lector.getId(), "", "", "", "", "", "");
        //Generamos un PrestamoComposite y le pasamos los datos de prestamo
        PrestamoComposite pc1 = new PrestamoComposite(prestamo.getId(), prestamo.getLector(), prestamo.getTotal_libros());
        lectorcomposite.agregarPrestamo(pc1); //aqui ya se hace la insercion y busqueda del elemento en baseD
        listaprestamos = lectorcomposite.listar();
    }//GEN-LAST:event_btngenerarprestamoActionPerformed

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

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
       detalleDAO.eliminar(obdetalle.getId());
    }//GEN-LAST:event_btneliminarActionPerformed

    private void tablaDatosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaDatosMouseClicked
        // TODO add your handling code here:
        int fila = tablaDatos.rowAtPoint(evt.getPoint());
        int id = Integer.parseInt(tablaDatos.getValueAt(fila,0).toString());
        for (Detalle_prestamo dp : listadetalles) {
            if (id == dp.getId()) {
                obdetalle = dp;
                
            }
            
        }
    }//GEN-LAST:event_tablaDatosMouseClicked
    private void listarDetalles(){
        DefaultTableModel modelo = new DefaultTableModel(new Object[]{
            "ID","Libro","Prestamo","Fecha Prestamo","Fecha Limite","Cantidad Copias"
        },0);
        
        listadetalles = detalleDAO.listar(oblector);
        
        
        for (Detalle_prestamo dp : listadetalles) {
            Libro libro = librodao.consultarById(dp.getLibro().getId());
            modelo.addRow(new Object[]{
                dp.getId(),
                libro.getTitulo(),
                dp.getPrestamo().getId(),
                dp.getFecha_prestamo(),
                dp.getFecha_limite(),
                dp.getCantidad_copias()
            });
            
            
        }
        tablaDatos.setModel(modelo);
        
        
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnañadirprestamos;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btngenerarprestamo;
    private javax.swing.JButton btnvalidarlector;
    private javax.swing.JButton btnvalidarlector1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panel_edit_book;
    private javax.swing.JTable tablaDatos;
    private javax.swing.JTextField txtCopias;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtFechaLimite;
    private javax.swing.JTextField txtLibro;
    private javax.swing.JTextField txt_FechaPrestamo;
    // End of variables declaration//GEN-END:variables
}
