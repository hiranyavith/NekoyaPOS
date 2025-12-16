/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package GUI.Stock;


import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modal.MySQL;

/**
 *
 * @author User
 */
public class StockOut extends javax.swing.JPanel {

    public static HashMap<String, String> userDataMap = new HashMap<>();
    public static HashMap<String, String> userDataMap1 = new HashMap<>();
    public static HashMap<String, Integer> AreaMap1 = new HashMap<>();
    public static HashMap<String, Integer> AreaMap = new HashMap<>();
    public static HashMap<String, Integer> ItemMap = new HashMap<>();
    public static HashMap<String, Integer> ItemMap1 = new HashMap<>();

    private void loadArea() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `hotel_area`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("area_name"));
                AreaMap.put(resultSet.getString("area_name"), resultSet.getInt("area_id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox5.setModel(model);
//            jComboBox2.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadArea1() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `hotel_area`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("area_name"));
                AreaMap1.put(resultSet.getString("area_name"), resultSet.getInt("area_id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
//            jComboBox4.setModel(model);
            jComboBox2.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadUserData() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `emp_details`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("emp_name"));
                userDataMap.put(resultSet.getString("emp_name"), resultSet.getString("emp_nic"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox3.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadUserData2() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `emp_details`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("emp_name"));
                userDataMap1.put(resultSet.getString("emp_name"), resultSet.getString("emp_nic"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox6.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadItems() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `stock`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("item_name"));
                ItemMap.put(resultSet.getString("item_name"), resultSet.getInt("item_id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox1.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadItems1() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `stock`");
            Vector<String> vector = new Vector<>();
            vector.add("Select");
            while (resultSet.next()) {
                vector.add(resultSet.getString("item_name"));
                ItemMap1.put(resultSet.getString("item_name"), resultSet.getInt("item_id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox4.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadQty(int itemId) {
        try {
            if (itemId != 0) {
                ResultSet resultSet = MySQL.execute("SELECT * FROM `stock` WHERE `item_id` = '" + itemId + "' ");
                if (resultSet.next()) {
                    jTextField2.setText(resultSet.getString("qty"));
                }
            } else {
                jTextField2.setText("");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void reset() {

        jTextField1.setText("");
        jTextField2.setText("");

        if (jComboBox1.getItemCount() > 0) {
            jComboBox1.setSelectedIndex(0);
        }
        if (jComboBox2.getItemCount() > 0) {
            jComboBox2.setSelectedIndex(0);
        }
        if (jComboBox3.getItemCount() > 0) {
            jComboBox3.setSelectedIndex(0);
        }

        if (jComboBox4.getItemCount() > 0) {
            jComboBox4.setSelectedIndex(0);
        }
        if (jComboBox5.getItemCount() > 0) {
            jComboBox5.setSelectedIndex(0);
        }
        if (jComboBox6.getItemCount() > 0) {
            jComboBox6.setSelectedIndex(0);
        }

        jComboBox3.setEnabled(true);
        jTable1.setEnabled(true);

        jButton2.setEnabled(false);
        jTextField2.setEnabled(false);
        jLabel10.setVisible(false);
        jTextField3.setVisible(false);
        jTextField3.setEnabled(false);

        jButton1.setEnabled(true);
        jComboBox4.setEnabled(true);
        jComboBox5.setEnabled(true);
        jComboBox6.setEnabled(true);

    }

 public void iteamSearch(int item, int area, String employee) {

        try {
            var query = "";
            if (area == 0 && item != 0 && employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.stock_item_id = '" + item + "'  ORDER BY out_stock_id ASC ";
            } else if (area != 0 && item == 0 && employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.hotel_area_area_id = '" + area + "'  ORDER BY out_stock_id ASC ";
            } else if (area == 0 && item == 0 && !employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.emp_details_emp_nic = '" + employee + "'  ORDER BY out_stock_id ASC ";
            } else if (area != 0 && item != 0 && !employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.hotel_area_area_id = '" + area + "' "
                        + " AND stock_out.stock_item_id = '" + item + "'  AND stock_out.emp_details_emp_nic = '" + employee + "'"
                        + " ORDER BY out_stock_id ASC ";
            } else if (area != 0 && item == 0 && !employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.hotel_area_area_id = '" + area + "' AND stock_out.emp_details_emp_nic = '" + employee + "'"
                        + " ORDER BY out_stock_id ASC ";
            } else if (area != 0 && item != 0 && employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.hotel_area_area_id = '" + area + "' AND stock_out.stock_item_id = '" + item + "' "
                        + " ORDER BY out_stock_id ASC ";
            } else if (area == 0 && item != 0 && !employee.equals("0")) {
                query = "SELECT * FROM stock_out"
                        + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                        + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                        + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id"
                        + " WHERE stock_out.stock_item_id = '" + item + "'  AND stock_out.emp_details_emp_nic = '" + employee + "'"
                        + " ORDER BY out_stock_id ASC ";
            } else {
                query = "SELECT * FROM stock_out"
                    + " INNER JOIN stock ON stock_out.stock_item_id=stock.item_id "
                    + " INNER JOIN emp_details ON stock_out.emp_details_emp_nic=emp_details.emp_nic "
                    + " INNER JOIN hotel_area ON stock_out.hotel_area_area_id=hotel_area.area_id ORDER BY out_stock_id ASC";
            }
            ResultSet resultSet = MySQL.execute(query);
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            while (resultSet.next()) {
                Vector<String> vector = new Vector<>();

                vector.add(resultSet.getString("out_stock_id"));
                vector.add(resultSet.getString("item_name"));
                vector.add(resultSet.getString("qty"));
                vector.add(resultSet.getString("area_name"));
                vector.add(resultSet.getString("emp_name"));

                model.addRow(vector);
                jTable1.setModel(model);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadTabledata() {
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `stock_out`"
                    + " INNER JOIN `stock` ON `stock_out`.`stock_item_id`=`stock`.`item_id` "
                    + " INNER JOIN `emp_details` ON `stock_out`.`emp_details_emp_nic`=`emp_details`.`emp_nic` "
                    + " INNER JOIN `hotel_area` ON `stock_out`.`hotel_area_area_id`=`hotel_area`.`area_id` ORDER BY `out_stock_id` ASC ");
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            while (resultSet.next()) {
                Vector<String> vector = new Vector<>();

                vector.add(resultSet.getString("out_stock_id"));
                vector.add(resultSet.getString("item_name"));
                vector.add(resultSet.getString("qty"));
                vector.add(resultSet.getString("area_name"));
                vector.add(resultSet.getString("emp_name"));

                model.addRow(vector);
                jTable1.setModel(model);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public StockOut() {
        initComponents();
        loadArea();
        loadArea1();
        loadUserData();
        loadUserData2();
        loadItems1();
        loadItems();
        loadTabledata();
        jButton2.setEnabled(false);
        jTextField2.setEnabled(false);
        jLabel10.setVisible(false);
        jTextField3.setVisible(false);
        jTextField3.setEnabled(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialog1 = new javax.swing.JDialog();
        jDialog2 = new javax.swing.JDialog();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jComboBox5 = new javax.swing.JComboBox<>();
        jComboBox6 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jDialog2Layout = new javax.swing.GroupLayout(jDialog2.getContentPane());
        jDialog2.getContentPane().setLayout(jDialog2Layout);
        jDialog2Layout.setHorizontalGroup(
            jDialog2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog2Layout.setVerticalGroup(
            jDialog2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Stock Out");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel1)
                .addContainerGap(1105, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setLayout(new java.awt.BorderLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Iteam : ");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Quantity : ");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Area : ");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Employee : ");

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton1.setBackground(new java.awt.Color(0, 204, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Out Stock");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 0, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Update Out Stock");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Available Quantity : ");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("Out Stock ID : ");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField1)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(12, 12, 12)
                        .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField3)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel5))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(140, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3, java.awt.BorderLayout.LINE_START);

        jPanel4.setLayout(new java.awt.BorderLayout());

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox4ItemStateChanged(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Iteam : ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Area :");

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox5ItemStateChanged(evt);
            }
        });
        jComboBox5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox5ActionPerformed(evt);
            }
        });

        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox6ItemStateChanged(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Employee : ");

        jButton4.setBackground(new java.awt.Color(204, 204, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setText("Search");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jComboBox5, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton4)
                .addGap(318, 318, 318))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3))
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel8)
                        .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9)))
                .addGap(11, 11, 11))
        );

        jPanel4.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 7, 10, 24));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item ID", "Item", "Quantity", "Area", "Employee"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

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
        }

        jPanel6.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        try {

            int qty = Integer.parseInt(jTextField1.getText());
            int outstockid = Integer.parseInt(jTextField3.getText());
            int availebleqty = Integer.parseInt(jTextField2.getText());
            String item = String.valueOf(jComboBox1.getSelectedItem());
            String area = String.valueOf(jComboBox2.getSelectedItem());
            String employee = String.valueOf(jComboBox3.getSelectedItem());

            Date now = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDate = formatter.format(now);

            if (jTextField3.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select item for update.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (item.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Item to Stock out.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (availebleqty == 0) {
                JOptionPane.showMessageDialog(this, "Please Select other item out of stock this item.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (jTextField1.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter stock out quantity.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (availebleqty < qty) {
                JOptionPane.showMessageDialog(this, "Please enter valide quantity for stock out.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (area.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Area of Resturant.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (employee.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Employee.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else {

                Integer itemTypeId = ItemMap.get(item);
                Integer areaId = AreaMap1.get(area);
                String employeeId = userDataMap.get(employee);
                int selectedRow = jTable1.getSelectedRow();
                int previuseqty = Integer.parseInt((String) jTable1.getValueAt(selectedRow, 2));
                int mqty = qty - previuseqty;
                MySQL.execute("UPDATE `stock_out` SET `qty` = '" + qty + "',`stock_item_id` = '" + itemTypeId + "',`emp_details_emp_nic` = '" + employeeId + "',`hotel_area_area_id` = '" + areaId + "' WHERE `out_stock_id` = '" + outstockid + "'");
                MySQL.execute("UPDATE `stock` SET `qty`= `qty` - '" + mqty + "' WHERE item_id = '" + itemTypeId + "' ");
                JOptionPane.showMessageDialog(this, "Record Update Successfully", "Stock Registration", JOptionPane.INFORMATION_MESSAGE);
                reset();
                loadTabledata();
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Please try Again", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged

        String type = String.valueOf(jComboBox1.getSelectedItem());

        int itemTypeId;

        if (type.equals("Select")) {
            itemTypeId = 0;
        } else {
            itemTypeId = ItemMap.get(type);
        }

        loadQty(itemTypeId);
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        try {

            int availebleqty = 0;
            int qty = 0;
            String item = String.valueOf(jComboBox1.getSelectedItem());
            String area = String.valueOf(jComboBox2.getSelectedItem());
            String employee = String.valueOf(jComboBox3.getSelectedItem());

            if (jTextField2.getText().isEmpty()) {

            } else {
                availebleqty = Integer.parseInt(jTextField2.getText());
            }
            if (jTextField1.getText().isEmpty()) {

            } else {
                qty = Integer.parseInt(jTextField1.getText());

            }

            Date now = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDate = formatter.format(now);

            if (item.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Item to Stock out.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (availebleqty == 0) {
                JOptionPane.showMessageDialog(this, "Please Select other item out of stock this item.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (jTextField1.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter stock out quantity.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (availebleqty < qty) {
                JOptionPane.showMessageDialog(this, "Please enter valide quantity for stock out.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (area.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Area of Resturant.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else if (employee.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please Select Employee.", "Stock Out", JOptionPane.WARNING_MESSAGE);
            } else {

                Integer itemTypeId = ItemMap.get(item);
                Integer areaId = AreaMap1.get(area);
                String employeeId = userDataMap.get(employee);

                MySQL.execute("INSERT INTO `stock_out` (`qty`,`stock_item_id`,`stock_out_datetime`,`emp_details_emp_nic`,`hotel_area_area_id`) "
                        + "VALUES ('" + qty + "','" + itemTypeId + "','" + formattedDate + "','" + employeeId + "','" + areaId + "')");

                MySQL.execute("UPDATE `stock` SET `qty`= `qty` - '" + qty + "' WHERE item_id = '" + itemTypeId + "' ");

                JOptionPane.showMessageDialog(this, "Record Added Success", "Stock Registration", JOptionPane.INFORMATION_MESSAGE);
                reset();
                loadTabledata();
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Something Went Wrong", "Please try Again", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {

            int row = jTable1.getSelectedRow();
            String stockoutid = String.valueOf(jTable1.getValueAt(row, 0));
            jTextField3.setText(stockoutid);
            jLabel10.setVisible(true);
            jTextField3.setVisible(true);

            String item = String.valueOf(jTable1.getValueAt(row, 1));
            jComboBox1.setSelectedItem(item);

            String qty = String.valueOf(jTable1.getValueAt(row, 2));
            jTextField1.setText(qty);

            String area = String.valueOf(jTable1.getValueAt(row, 3));
            jComboBox2.setSelectedItem(area);

            String employee = String.valueOf(jTable1.getValueAt(row, 4));
            jComboBox3.setSelectedItem(employee);

            jTable1.setEnabled(false);
            jButton1.setEnabled(false);
            jButton2.setEnabled(true);
            jComboBox4.setEnabled(false);
            jComboBox5.setEnabled(false);
            jComboBox6.setEnabled(false);

        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jComboBox4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox4ItemStateChanged

        String item = String.valueOf(jComboBox4.getSelectedItem());
        String area = String.valueOf(jComboBox5.getSelectedItem());
        String emp = String.valueOf(jComboBox6.getSelectedItem());

        int itemTypeId;
        int areaTypeId;
        String empTypeId;

        if (item.equals("Select")) {
            itemTypeId = 0;
        } else {
            itemTypeId = ItemMap1.get(item);
        }

        if (area.equals("Select")) {
            areaTypeId = 0;
        } else {
            areaTypeId = AreaMap.get(area);
        }

        if (emp.equals("Select")) {
            empTypeId = "0";
        } else {
            empTypeId = userDataMap1.get(emp);
        }
        loadTabledata();

        iteamSearch(itemTypeId, areaTypeId, empTypeId);

    }//GEN-LAST:event_jComboBox4ItemStateChanged

    private void jComboBox5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox5ItemStateChanged
        String item = String.valueOf(jComboBox4.getSelectedItem());
        String area = String.valueOf(jComboBox5.getSelectedItem());
        String emp = String.valueOf(jComboBox6.getSelectedItem());

        int itemTypeId;
        int areaTypeId;
        String empTypeId;

        if (item.equals("Select")) {
            itemTypeId = 0;
        } else {
            itemTypeId = ItemMap1.get(item);
        }

        if (area.equals("Select")) {
            areaTypeId = 0;
        } else {
            areaTypeId = AreaMap.get(area);
        }

        if (emp.equals("Select")) {
            empTypeId = "0";
        } else {
            empTypeId = userDataMap1.get(emp);
        }
        loadTabledata();
        iteamSearch(itemTypeId, areaTypeId, empTypeId);
    }//GEN-LAST:event_jComboBox5ItemStateChanged

    private void jComboBox6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox6ItemStateChanged
        String item = String.valueOf(jComboBox4.getSelectedItem());
        String area = String.valueOf(jComboBox5.getSelectedItem());
        String emp = String.valueOf(jComboBox6.getSelectedItem());

        int itemTypeId;
        int areaTypeId;
        String empTypeId;

        if (item.equals("Select")) {
            itemTypeId = 0;
        } else {
            itemTypeId = ItemMap1.get(item);
        }

        if (area.equals("Select")) {
            areaTypeId = 0;
        } else {
            areaTypeId = AreaMap.get(area);
        }

        if (emp.equals("Select")) {
            empTypeId = "0";
        } else {
            empTypeId = userDataMap1.get(emp);
        }
        loadTabledata();
        iteamSearch(itemTypeId, areaTypeId, empTypeId);

    }//GEN-LAST:event_jComboBox6ItemStateChanged

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        String item = String.valueOf(jComboBox4.getSelectedItem());
        String area = String.valueOf(jComboBox5.getSelectedItem());
        String emp = String.valueOf(jComboBox6.getSelectedItem());

        int itemTypeId;
        int areaTypeId;
        String empTypeId;

        if (item.equals("Select")) {
            itemTypeId = 0;
        } else {
            itemTypeId = ItemMap1.get(item);
        }

        if (area.equals("Select")) {
            areaTypeId = 0;
        } else {
            areaTypeId = AreaMap.get(area);
        }

        if (emp.equals("Select")) {
            empTypeId = "0";
        } else {
            empTypeId = userDataMap1.get(emp);
        }

        iteamSearch(itemTypeId, areaTypeId, empTypeId);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jComboBox5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JDialog jDialog2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
