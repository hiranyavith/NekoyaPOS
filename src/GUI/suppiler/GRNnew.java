/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package GUI.suppiler;

import static GUI.suppiler.SupplierDetailNew.statusMap;
import java.awt.Color;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modal.MySQL;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author Acer
 */
public class GRNnew extends javax.swing.JPanel {

    SimpleDateFormat sdf1 = new SimpleDateFormat("YYYY-MM-dd");
    HashMap<String, String> supplierMap = new HashMap<>();

    public GRNnew() {
        initComponents();
        loadData();
        loadSupplier();

        jButton7.setEnabled(true);
        jButton8.setEnabled(false);
        jLabel6.setText("No Item Selected");
    }

    private void Reset() {

        jTextField3.setText("");
        jTextField10.setText("");
        jTextField11.setText("");
        jTextField9.setText("");
        jTextField12.setText("");
        jDateChooser1.setDate(null);
        jDateChooser2.setDate(null);
        jTextField13.setText("");
    }

    private void loadSupplier() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `supplier_registraion`");
            Vector<String> v = new Vector();
            v.add("Select");
            while (rs.next()) {

                v.add(rs.getString("nic") + " - " + rs.getString("supplier_name"));
                supplierMap.put(rs.getString("supplier_name"), rs.getString("nic"));
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(v);
            jComboBox1.setModel(dcm);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadData() {

        try {

            ResultSet rs = MySQL.execute("SELECT * FROM `add_grn` ");

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {

                Vector<String> v = new Vector();
                v.add(rs.getString("id"));
                v.add(rs.getString("manufacture_date"));
                v.add(rs.getString("item"));

                v.add(rs.getString("order_qty"));
                v.add(rs.getString("received_qty"));
                v.add(rs.getString("unit_price"));
                v.add(rs.getString("total_price"));

                v.add(rs.getString("expire_date"));
                v.add(rs.getString("note"));

                model.addRow(v);
                jTable1.setModel(model);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void selectedRow() {
        int selectedRow = jTable1.getSelectedRow();
        String id = String.valueOf(jTable1.getValueAt(selectedRow, 0));
        jLabel6.setText(id);
        String item = String.valueOf(jTable1.getValueAt(selectedRow, 2));
        jTextField3.setText(item);
        String orderqty = String.valueOf(jTable1.getValueAt(selectedRow, 3));
        jTextField10.setText(orderqty);
        String receiveqty = String.valueOf(jTable1.getValueAt(selectedRow, 4));
        jTextField11.setText(receiveqty);
        String unitprice = String.valueOf(jTable1.getValueAt(selectedRow, 5));
        jTextField9.setText(unitprice);
        String totalprice = String.valueOf(jTable1.getValueAt(selectedRow, 6));
        jTextField12.setText(totalprice);
        String note = String.valueOf(jTable1.getValueAt(selectedRow, 8));
        jTextField13.setText(note);

        try {
            String manudate = String.valueOf(jTable1.getValueAt(selectedRow, 1));
            Date formattedmanudate = new SimpleDateFormat("yyyy-MM-dd").parse(manudate);
            jDateChooser1.setDate(formattedmanudate);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            String exdate = String.valueOf(jTable1.getValueAt(selectedRow, 7));
            Date formattedexdate = new SimpleDateFormat("yyyy-MM-dd").parse(exdate);
            jDateChooser2.setDate(formattedexdate);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jLabel12 = new javax.swing.JLabel();
        jTextField13 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(400, 536));

        jLabel1.setText("Item");

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        jLabel11.setText("Date");

        jLabel2.setText("Order Quantity");

        jLabel5.setText("Received Quantity");

        jTextField11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField11ActionPerformed(evt);
            }
        });

        jLabel3.setText("Unit Price");

        jTextField9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField9ActionPerformed(evt);
            }
        });

        jLabel9.setText("Total Price");

        jLabel10.setText("Expire Date");

        jLabel12.setText("Note");

        jLabel13.setText("supplier");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(0, 204, 51));
        jButton7.setText("Add");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(204, 204, 0));
        jButton8.setText("Update");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jLabel4.setText("Item Id:");

        jLabel6.setText("jLabel6");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(48, 48, 48)
                        .addComponent(jTextField12))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(52, 52, 52)
                        .addComponent(jTextField9))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel11))
                        .addGap(76, 76, 76)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 286, Short.MAX_VALUE)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField10)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField11))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel2)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField13)
                            .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField13, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(63, 63, 63)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.LINE_START);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", " Date", " Item", "Order Qty", "Received Qty", "Unit Price", "Total Price", "Expire Date", "note"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
            jTable1.getColumnModel().getColumn(3).setResizable(false);
            jTable1.getColumnModel().getColumn(4).setResizable(false);
            jTable1.getColumnModel().getColumn(5).setResizable(false);
            jTable1.getColumnModel().getColumn(6).setResizable(false);
            jTable1.getColumnModel().getColumn(7).setResizable(false);
            jTable1.getColumnModel().getColumn(8).setResizable(false);
        }

        jTextField1.setForeground(new java.awt.Color(153, 153, 153));
        jTextField1.setText("Search by item");
        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextField1FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField1FocusLost(evt);
            }
        });
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 0, 255));
        jButton3.setText("Print");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(255, 204, 204));
        jButton2.setText("Refresh");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 787, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(39, 39, 39))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 543, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField11ActionPerformed

    private void jTextField9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField9ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        String item = jTextField3.getText();
        Date manudate = jDateChooser1.getDate();
        String orderqty = jTextField10.getText();
        String receiveqty = jTextField11.getText();
        String unitprice = jTextField9.getText();
        String totalprice = jTextField12.getText();
        Date exdate = jDateChooser2.getDate();
        String note = jTextField13.getText();
        String supplier = String.valueOf(jComboBox1.getSelectedItem());
        //
        //        String formatteddate = sdf1.format(date);
        //        System.out.println(formatteddate);
        //        String formattedexdate = sdf1.format(exdate);
        //        System.out.println(formattedexdate);

        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please Enter item", "Warning", JOptionPane.INFORMATION_MESSAGE);
        } else if (manudate == null) {
            JOptionPane.showMessageDialog(this, "Please Select   Date", "Date Validation", JOptionPane.WARNING_MESSAGE);
        } else if (orderqty.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter ordered quantity", "Warning", JOptionPane.INFORMATION_MESSAGE);
            //        } else if (!orderqty.matches("^[0-9]+")) {
            //                JOptionPane.showMessageDialog(null, "Please Enter a Valid Order Quantity (Only Numbers)", "Warning", JOptionPane.WARNING_MESSAGE);

        } else if (receiveqty.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter received Quantity", "Warning", JOptionPane.INFORMATION_MESSAGE);

        } else if (unitprice.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter unit price", "Warning", JOptionPane.INFORMATION_MESSAGE);
        } else if (!unitprice.matches("^[0-9]+(\\.[0-9]{1,2})")) {
            JOptionPane.showMessageDialog(null, "Please Enter a  unit Price (e.g., 100, 100.50)\" ", "Invalid Unit Price", JOptionPane.WARNING_MESSAGE);

        } else if (totalprice.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter total price", "Warning", JOptionPane.INFORMATION_MESSAGE);
        } else if (!totalprice.matches("^[0-9]+(\\.[0-9]{1,2})")) {
            JOptionPane.showMessageDialog(null, "Please Enter a  total Price (e.g., 100, 100.50)\" ", "Invalid Unit Price", JOptionPane.WARNING_MESSAGE);

        } else if (exdate == null) {
            JOptionPane.showMessageDialog(this, "Please Select an Expiry Date", "Date Validation", JOptionPane.WARNING_MESSAGE);

        } else if (supplier.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select supplier", "Employee Registration", JOptionPane.WARNING_MESSAGE);

        } else {
            try {

                String formattedmanudate = sdf1.format(manudate);
                System.out.println(formattedmanudate);
                String formattedexdate = sdf1.format(exdate);
                System.out.println(formattedexdate);

                ResultSet rs = MySQL.execute("SELECT * FROM `add_grn` WHERE `item` = '" + item + "'");

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "This item is already exits", "Warning", JOptionPane.INFORMATION_MESSAGE);
                } else {

                    String[] parts = supplier.split(" - ");
                    String supplierNic = parts[1];
                    String nic = supplierMap.get(supplierNic);
                    System.out.println(nic);
                    MySQL.execute("INSERT INTO `add_grn` (`manufacture_date`,`item`,`unit_price`,`order_qty`,`total_price`,`received_qty`,`expire_date`,`note`,`supplier_nic`) VALUES "
                            + "('" + formattedmanudate + "','" + item + "','" + unitprice + "','" + orderqty + "','" + totalprice + "','" + receiveqty + "','" + formattedexdate + "','" + note + "','" + nic + "') ");
                    JOptionPane.showMessageDialog(null, "Registration success", "success", JOptionPane.INFORMATION_MESSAGE);
                    Reset();
                    loadData();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }

        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed

        String item = jTextField3.getText();
        String orderqty = jTextField10.getText();
        String receiveqty = jTextField11.getText();
        String unitprice = jTextField9.getText();
        String totalprice = jTextField12.getText();
        Date manudate = jDateChooser1.getDate();
        Date exdate = jDateChooser2.getDate();
        String note = jTextField13.getText();
        String supplier = String.valueOf(jComboBox1.getSelectedItem());
        String id = jLabel6.getText();

        if (item.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please Enter item", "Warning", JOptionPane.INFORMATION_MESSAGE);
        } else if (manudate == null) {
            JOptionPane.showMessageDialog(this, "Please Select   Date", "Date Validation", JOptionPane.WARNING_MESSAGE);

        } else if (orderqty.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter ordered quantity", "Warning", JOptionPane.INFORMATION_MESSAGE);
            //        } else if (!orderqty.matches("^[0-9]+")) {
            //                JOptionPane.showMessageDialog(null, "Please Enter a Valid Order Quantity (Only Numbers)", "Warning", JOptionPane.WARNING_MESSAGE);

        } else if (receiveqty.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter received Quantity", "Warning", JOptionPane.INFORMATION_MESSAGE);

        } else if (unitprice.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter unit price", "Warning", JOptionPane.INFORMATION_MESSAGE);
        } else if (!unitprice.matches("^[0-9]+(\\.[0-9]{1,2})")) {
            JOptionPane.showMessageDialog(null, "Please Enter a  unit Price (e.g., 100, 100.50)\" ", "Invalid Unit Price", JOptionPane.WARNING_MESSAGE);

        } else if (totalprice.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter total price", "Warning", JOptionPane.INFORMATION_MESSAGE);

        } else if (!totalprice.matches("^[0-9]+(\\.[0-9]{1,2})")) {
            JOptionPane.showMessageDialog(null, "Please Enter total Price (e.g., 100, 100.50)", "Warning", JOptionPane.WARNING_MESSAGE);

        } else if (exdate == null) {
            JOptionPane.showMessageDialog(this, "Please Select an Expiry Date", "Date Validation", JOptionPane.WARNING_MESSAGE);

        } else if (supplier.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select supplier", "Employee Registration", JOptionPane.WARNING_MESSAGE);

        } else {

            try {
                String formattedmanudate = sdf1.format(manudate);
                System.out.println(formattedmanudate);
                String formattedexdate = sdf1.format(exdate);
                System.out.println(formattedexdate);

                MySQL.execute("UPDATE `add_grn` SET `manufacture_date`= '" + formattedmanudate + "',`item`='" + item + "', `order_qty`='" + orderqty + "',`received_qty`= '" + receiveqty + "'"
                        + ",`expire_date`='" + formattedexdate + "', `unit_price`= '" + unitprice + "',`total_price`= '" + totalprice + "',`note`= '" + note + "' WHERE "
                        + "`id`='" + id + "'");
                JOptionPane.showMessageDialog(null, "Update Successfully", "success", JOptionPane.INFORMATION_MESSAGE);

                Reset();
                loadData();

            } catch (Exception e) {

                e.printStackTrace();
            }

        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 1) {
            selectedRow();
            jButton7.setEnabled(false);

            jButton8.setEnabled(true);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField1FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusGained
        if (jTextField1.getText().equals("Search by item")) {
            jTextField1.setText("");
            jTextField1.setForeground(new Color(153, 153, 153));
        }
    }//GEN-LAST:event_jTextField1FocusGained

    private void jTextField1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusLost
        if (jTextField1.getText().equals("")) {
            jTextField1.setText("Search by item");
            jTextField1.setForeground(new Color(153, 153, 153));
        }
    }//GEN-LAST:event_jTextField1FocusLost

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        String ItemName = jTextField1.getText().trim();

        try {

            ResultSet rs = MySQL.execute("SELECT * FROM `add_grn` WHERE `item` LIKE '%" + ItemName + "%'");

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Vector<String> v = new Vector<>();
                v.add(rs.getString("manufacture_date"));
                v.add(rs.getString("item"));

                v.add(rs.getString("order_qty"));
                v.add(rs.getString("received_qty"));
                v.add(rs.getString("unit_price"));
                v.add(rs.getString("total_price"));
                v.add(rs.getString("expire_date"));
                v.add(rs.getString("note"));

                model.addRow(v); // Add the row to the table
            }

            if (model.getRowCount() == 0) {
                // If no data was found, clear the table
                JOptionPane.showMessageDialog(this, "No Item found with the name: " + ItemName, "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print the exception for debugging
            JOptionPane.showMessageDialog(this, "An error occurred while searching for suppliers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/nekoya_db?zeroDateTimeBehavior=convertToNull", "root", "Inter@357#%&");

            String reportPath = "src\\Reports\\supplier_invoice.jrxml";

            JasperReport jr = JasperCompileManager.compileReport(reportPath);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, conn);

            JasperViewer.viewReport(jp,false);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Reset();
        jTextField1.setText("");
        loadData();
        jButton7.setEnabled(true);

        jButton8.setEnabled(false);
        jLabel6.setText("No Item Selected");

    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
