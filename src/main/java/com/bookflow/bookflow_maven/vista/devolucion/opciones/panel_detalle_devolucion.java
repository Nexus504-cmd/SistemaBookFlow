/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bookflow.bookflow_maven.vista.devolucion.opciones;

import com.bookflow.bookflow_maven.composite.DetallePrestamoLeaf;
import com.bookflow.bookflow_maven.composite.LectorComposite;
import com.bookflow.bookflow_maven.composite.PrestamoComponent;
import com.bookflow.bookflow_maven.composite.PrestamoComposite;
import com.bookflow.bookflow_maven.composite.devolucion.DetalleDevolucionLeaf;
import com.bookflow.bookflow_maven.composite.devolucion.DevolucionComponent;
import com.bookflow.bookflow_maven.composite.devolucion.DevolucionComposite;
import com.bookflow.bookflow_maven.composite.devolucion.LectorCompositeD;
import com.bookflow.bookflow_maven.dao.Detalle_devolucionDAO;
import com.bookflow.bookflow_maven.dao.DevolucionDAO;
import com.bookflow.bookflow_maven.daoimpl.Detalle_devolucionDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.Detalle_prestamoDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.DevolucionDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.LectorDAOIMPL;
import com.bookflow.bookflow_maven.daoimpl.LibroDAOIMPL;
import com.bookflow.bookflow_maven.entidades.Detalle_devolucion;
import javax.swing.JOptionPane;
import com.bookflow.bookflow_maven.entidades.*;
import com.bookflow.bookflow_maven.entidades.Devolucion;
import com.bookflow.bookflow_maven.entidades.Lector;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;

public class panel_detalle_devolucion extends javax.swing.JPanel {
    Detalle_devolucion dd;

    Lector oblector;

// I. VARIABLES DE ESTADO Y DAO
    private Detalle_devolucionDAO detalleDAO = new Detalle_devolucionDAOIMPL();
    private LectorDAOIMPL lectordao = new LectorDAOIMPL();
    private LibroDAOIMPL librodao = new LibroDAOIMPL();
    private DevolucionDAO devoluciondao = new DevolucionDAOIMPL();
    private Detalle_prestamoDAOIMPL detalle_prestamodao = new Detalle_prestamoDAOIMPL();
    private int idDetalleSeleccionado = 0;
    List<DevolucionComponent> listadevoluciones = null;

    List<PrestamoComponent> listaprestamos = null;
    List<PrestamoComponent> listadprestamos = null;

    boolean cargardatos = false;
    boolean activaracciones = false;

    public panel_detalle_devolucion() {
        initComponents();
    }

    private void limpiarCampos() {
        txtDni.setText("");

        txt_FechaDevolucion.setText("");
        txtEstado.setText("");
        txtLibro.setText("");
        idDetalleSeleccionado = 0;
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_edit_book = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDatos = new javax.swing.JTable();
        txtDni = new javax.swing.JTextField();
        txtLibro = new javax.swing.JTextField();
        txt_FechaDevolucion = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtEstado = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnvalidarlector = new javax.swing.JButton();
        btnvalidarlector1 = new javax.swing.JButton();
        btnañadirprestamos = new javax.swing.JButton();
        btngenerardevolucion = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        boxprestamo = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        boxdetalleprestamo = new javax.swing.JComboBox<>();
        btneliminar = new javax.swing.JButton();

        panel_edit_book.setBackground(new java.awt.Color(255, 255, 255));
        panel_edit_book.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Detalles de Devolucion");
        panel_edit_book.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 17, 250, 42));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("DNI");
        panel_edit_book.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, 28));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("fecha de Devolucion");
        panel_edit_book.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 143, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Libro");
        panel_edit_book.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 140, -1, -1));

        tablaDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Id_Devolucion", "Nombre ", "Apellido", "Dni", "Libro", "Fecha devolucion", "Estado"
            }
        ));
        tablaDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaDatos);
        if (tablaDatos.getColumnModel().getColumnCount() > 0) {
            tablaDatos.getColumnModel().getColumn(0).setResizable(false);
            tablaDatos.getColumnModel().getColumn(6).setResizable(false);
        }

        panel_edit_book.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 294, 933, 435));

        txtDni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDniActionPerformed(evt);
            }
        });
        panel_edit_book.add(txtDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 122, -1));
        panel_edit_book.add(txtLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 140, 149, -1));
        panel_edit_book.add(txt_FechaDevolucion, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, 120, -1));

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 259, 130, -1));

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("estado");
        panel_edit_book.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 200, -1, -1));

        txtEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEstadoActionPerformed(evt);
            }
        });
        panel_edit_book.add(txtEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, 120, -1));

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 121, -1));

        btnvalidarlector.setText("Ver Libros");
        panel_edit_book.add(btnvalidarlector, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 140, -1, -1));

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
        panel_edit_book.add(btnañadirprestamos, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 260, 100, -1));

        btngenerardevolucion.setText("Generar Devolucion");
        btngenerardevolucion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngenerardevolucionActionPerformed(evt);
            }
        });
        panel_edit_book.add(btngenerardevolucion, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 90, -1, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Prestamo");
        panel_edit_book.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, -1, -1));

        boxprestamo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        panel_edit_book.add(boxprestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 120, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("D.Prestamo");
        panel_edit_book.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 180, -1, -1));

        boxdetalleprestamo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        panel_edit_book.add(boxdetalleprestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 180, 250, -1));

        btneliminar.setText("Eliminar");
        btneliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarActionPerformed(evt);
            }
        });
        panel_edit_book.add(btneliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 260, -1, -1));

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

    private void txtEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEstadoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        listadevoluciones = null;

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

        } else {

            listadprestamos = null;
            listadprestamos = new ArrayList<>();

            System.out.println("Lector: " + oblector.toString());
            LectorComposite lc = new LectorComposite(
                    oblector.getId(),
                    oblector.getNombre(),
                    oblector.getApellido(),
                    oblector.getDni(),
                    oblector.getCorreo(),
                    oblector.getTelefono(),
                    oblector.getContraseña()
            );
            //El LectorComposite tiene una lsita de prestamos
            listaprestamos = lc.listar();
            //Recorrer cada  prestamo
            for (PrestamoComponent pc : listaprestamos) {
                //
                PrestamoComposite pcc = (PrestamoComposite) pc;
                //Cada prestamo tiene su lista de detalles
                for (PrestamoComponent pcdetalle : pcc.listar()) {
                    //Cada detalle tiene un id asignado de libro
                    DetallePrestamoLeaf detalle = (DetallePrestamoLeaf) pcdetalle;
                    System.out.println(detalle.toString());
                    //Se asigna cada detalle a la lista detalle
                    listadprestamos.add(detalle);
                    //Se crea el objeto libro para cada detalel y se agrega  a la lista
                }

            }
            //Llenado de prestamo

            llenadoboxprestamo();
            this.cargardatos = true;
            System.out.println(cargardatos);

            llenadodeboxdprestamo();

        }
    }//GEN-LAST:event_btnvalidarlector1ActionPerformed

    private void btngenerardevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngenerardevolucionActionPerformed
        // TODO add your handling code here:
        Lector lector = lectordao.consultarByDNI(txtDni.getText());
        if (lector == null) {
            JOptionPane.showMessageDialog(null, "Cliente Inválido");
            return;
        }
        Devolucion devolucion = new Devolucion(0, lector, 0);

        LectorCompositeD lectorcomposite = new LectorCompositeD(lector.getId(), "", "", "", "", "", "");
        //Generamos un DevolucionComposite y le pasamos los datos de devolucion
        DevolucionComposite dc1 = new DevolucionComposite(devolucion.getId(), devolucion.getLector(), devolucion.getTotal_libros());
        lectorcomposite.agregarDevolucion(dc1); //aqui ya se hace la insercion y busqueda del elemento en baseD
        listadevoluciones = lectorcomposite.listar();
    }//GEN-LAST:event_btngenerardevolucionActionPerformed

    private void btnañadirprestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnañadirprestamosActionPerformed
        if (listadevoluciones == null) {
            JOptionPane.showMessageDialog(null, "Genere nuevo prestamo");
            return;

        }
        try {
            // TODO add your handling code here:

            DevolucionComposite pc = (DevolucionComposite) listadevoluciones.get(listadevoluciones.size() - 1);
            Libro libro = librodao.consultarByISBN(txtLibro.getText());
            Detalle_devolucion detalledevolucion = new Detalle_devolucion();
            String comboboxdetalleprestamo = boxdetalleprestamo.getSelectedItem().toString();
            String obtencionid = comboboxdetalleprestamo.replaceAll("\\D+", "");
            Detalle_prestamo detalleprestamo = detalle_prestamodao.consultarById(Integer.parseInt(obtencionid));
            detalledevolucion.setId(0);
            detalledevolucion.setLibro(libro);
            detalledevolucion.setD_prestamo(detalleprestamo);
            detalledevolucion.setDevolucion((Devolucion) listadevoluciones.get(listadevoluciones.size() - 1));//pasamos el ultimo prestamo

            java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("yyyy-MM-dd");
            String fechaDevolucionText = txt_FechaDevolucion.getText().trim();
            detalledevolucion.setFecha_devolucion(formato.parse(fechaDevolucionText));
            detalledevolucion.setEstado(txtEstado.getText());

            DetalleDevolucionLeaf detalle_devolucion_leaf = new DetalleDevolucionLeaf(
                    detalledevolucion.getId(),
                    detalledevolucion.getD_prestamo(),
                    detalledevolucion.getLibro(),
                    detalledevolucion.getDevolucion(),
                    detalledevolucion.getFecha_devolucion(),
                    detalledevolucion.getEstado()
            );
            pc.agregarDetalle(detalle_devolucion_leaf);
        } catch (ParseException ex) {
            Logger.getLogger(panel_detalle_devolucion.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnañadirprestamosActionPerformed

    private void tablaDatosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaDatosMouseClicked
        // TODO add your handling code here:
        int fila = tablaDatos.rowAtPoint(evt.getPoint());
        int id = Integer.parseInt(tablaDatos.getValueAt(fila, 0).toString());
        
        dd = detalleDAO.consultarById(id);
        
    }//GEN-LAST:event_tablaDatosMouseClicked

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
        // TODO add your handling code here:
        
        detalleDAO.eliminar(dd.getId());
    }//GEN-LAST:event_btneliminarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxdetalleprestamo;
    private javax.swing.JComboBox<String> boxprestamo;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnañadirprestamos;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btngenerardevolucion;
    private javax.swing.JButton btnvalidarlector;
    private javax.swing.JButton btnvalidarlector1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panel_edit_book;
    private javax.swing.JTable tablaDatos;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JTextField txtLibro;
    private javax.swing.JTextField txt_FechaDevolucion;
    // End of variables declaration//GEN-END:variables

    private void llenadoboxprestamo() {
        boxprestamo.removeAllItems();
        for (PrestamoComponent pc : listaprestamos) {
            PrestamoComposite pcc = (PrestamoComposite) pc;
            System.out.println("Entrando en el metodo lleandoboxprestamo");
            System.out.println(pcc.toString());
            String texto = "Prestamo: " + pcc.getId();
            boxprestamo.addItem(texto);

        }

    }

    private void llenadodeboxdprestamo() {
        activaracciones = cargardatos;
        if (!activaracciones) {
            System.out.println("La condicion para activar acciones es falsa");
            return;
        }
        System.out.println("Entrando a los metodos de acciones de lelando de Dprestamos");
        boxdetalleprestamo.removeAllItems();
        boxprestamo.addActionListener(e -> {
            metodosdellenado();

        });
        listarDetalles() ;

    }

    private void metodosdellenado() {
        String seleccion = (String) boxprestamo.getSelectedItem();

        boxdetalleprestamo.removeAllItems();

        for (PrestamoComponent pc : listadprestamos) {
            DetallePrestamoLeaf detalle = (DetallePrestamoLeaf) pc;
            Libro libro = librodao.consultarById(detalle.getLibro().getId());
            detalle.setLibro(libro);
            if (seleccion.equals(String.valueOf("Prestamo: " + detalle.getPrestamo().getId()))) {

                System.out.println(detalle.toString());
                String texto = "Detalle: " + detalle.getId();
                boxdetalleprestamo.addItem(texto);
            }

        }

    }

    private void listarDetalles() {
        DefaultTableModel modelo = new DefaultTableModel(new Object[]{
            "ID","Libro","Devolucion","Fecha Devolucion","Estado"
        
        },0);
        
        boxdetalleprestamo.addActionListener(e->{
            String valor = boxdetalleprestamo.getSelectedItem().toString();
            int id = Integer.parseInt(valor.replaceAll("\\D+", ""));

            
            for(DevolucionComponent dc : listadevoluciones){
                DevolucionComposite dcc = (DevolucionComposite) dc;
                
                for (DevolucionComponent ddc : dcc.listar()) {
                    DetalleDevolucionLeaf ddf  = (DetalleDevolucionLeaf) ddc;
                    if (id == ddf.getD_prestamo().getId()) {
                        Libro libro = librodao.consultarById(ddf.getLibro().getId());
                        modelo.addRow(new Object[]{
                            ddf.getId(),
                            libro.getTitulo(),
                            ddf.getDevolucion().getId(),
                            ddf.getFecha_devolucion(),
                            ddf.getEstado()
 
                        });
                        
                        
                    }
                    
                }
            }
            tablaDatos.setModel(modelo);
            
            
        
        });
        

    }

}
