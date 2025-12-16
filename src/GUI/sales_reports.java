/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.BorderFactory;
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
 * @author VASITHA PERERA
 */
public class sales_reports extends javax.swing.JPanel {

    /**
     * Creates new form sales_reports
     */
    public sales_reports() {
        initComponents();
        loadprofit("SELECT * FROM `profit`");
        loadexpenses("SELECT * FROM `add_grn`");
        loadincome("SELECT * FROM `order`"
                + "INNER JOIN `customer_registration` ON `order`.`customer_mobile`=`customer_registration`.`mobile`");
        jTable1.getTableHeader().setBackground(new Color(41, 128, 185));
        jTable2.getTableHeader().setBackground(new Color(41, 128, 185));
        jTable3.getTableHeader().setBackground(new Color(41, 128, 185));

        jPanel3.setBorder(BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(new Color(52, 152, 219), 1, true),
                new javax.swing.border.EmptyBorder(10, 10, 10, 10)
        ));

    }

    private double calculateTotal(javax.swing.JTable table) {
        double total = 0.0;

        try {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            int rowCount = model.getRowCount();
            int amountColumnIndex = 2; // Index of the "amount" column (zero-based)

            for (int i = 0; i < rowCount; i++) {
                String amountStr = model.getValueAt(i, amountColumnIndex).toString();
                total += Double.parseDouble(amountStr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    private void updateTotals() {
        // Calculate totals for each table
        double totalIncome = calculateTotal(jTable1); // Income
        double totalExpenses = calculateTotal(jTable2); // Expenses
        double totalProfit = totalIncome - totalExpenses; // Profit

        // Update the labels
        jLabel4.setText("Total Income: " + totalIncome);
        jLabel5.setText("Total Expenses: " + totalExpenses);
        jLabel6.setText("Profit: " + totalProfit);
    }

    private void loadincome(String query) {
        try {
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            ResultSet rs = MySQL.execute(query);

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("order_date_time"));
                v.add(rs.getString("customer_mobile"));
                v.add(rs.getString("subtotal"));
                model.addRow(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        updateTotals(); // Update totals after loading data
    }

    private void loadexpenses(String query) {
        try {
            DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
            model.setRowCount(0);

            ResultSet rs = MySQL.execute(query);

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("manufacture_date"));
                v.add(rs.getString("item"));
                v.add(rs.getString("total_price"));
                model.addRow(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        updateTotals(); // Update totals after loading data
    }

    private void loadprofit(String query) {
        try {
            DefaultTableModel model = (DefaultTableModel) jTable3.getModel();
            model.setRowCount(0);

            ResultSet rs = MySQL.execute(query);

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString("date"));
                v.add(rs.getString("description"));
                v.add(rs.getString("amount"));
                model.addRow(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        updateTotals(); // Update totals after loading data
    }

    private void resetFilters() {
        jDateChooser1.setDate(null);
        jDateChooser2.setDate(null);

        // Reload all data
        loadincome("SELECT * FROM `order`");
        loadexpenses("SELECT * FROM `add_grn`");
        loadprofit("SELECT * FROM `profit`");

        updateTotals(); // Update totals after resetting
    }

    private void filterByDateRange() {
        try {
            // Get the start and end dates from the date choosers
            java.util.Date startDate = jDateChooser1.getDate();
            java.util.Date endDate = jDateChooser2.getDate();

            if (startDate == null || endDate == null) {
                JOptionPane.showMessageDialog(this, "Please select both start and end dates.", "Missing Dates", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Convert util.Date to sql.Date
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            // Construct the WHERE clause for the date range
            String dateRangeClause = "`order_date_time` BETWEEN '" + sqlStartDate + "' AND '" + sqlEndDate + "'";

            // Build the queries for each table
            String incomeQuery = "SELECT * FROM `order` WHERE " + dateRangeClause;
            String expensesQuery = "SELECT * FROM `add_grn` WHERE `manufacture_date` BETWEEN '" + sqlStartDate + "' AND '" + sqlEndDate + "'";
            String profitQuery = "SELECT * FROM `profit` WHERE `date` BETWEEN '" + sqlStartDate + "' AND '" + sqlEndDate + "'";

            // Load data into the tables
            loadincome(incomeQuery);
            loadexpenses(expensesQuery);
            loadprofit(profitQuery);

            updateTotals(); // Update totals after filtering
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while filtering data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jPanel3.setPreferredSize(new java.awt.Dimension(1534, 150));
        jPanel3.setLayout(new java.awt.GridLayout(1, 0, 25, 0));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(41, 128, 185));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/income.png"))); // NOI18N
        jLabel4.setText("                                                                      jLabel4");
        jLabel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(52, 152, 219), 2, true));
        jLabel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel4.setMaximumSize(new java.awt.Dimension(472, 104));
        jLabel4.setMinimumSize(new java.awt.Dimension(472, 104));
        jLabel4.setOpaque(true);
        jLabel4.setPreferredSize(new java.awt.Dimension(472, 104));
        jPanel3.add(jLabel4);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(41, 128, 185));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/expenses.png"))); // NOI18N
        jLabel5.setText("                                                                                jLabel4");
        jLabel5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(52, 152, 219), 2, true));
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel5.setOpaque(true);
        jPanel3.add(jLabel5);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(41, 128, 185));
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/profit.png"))); // NOI18N
        jLabel6.setText("                                                                               jLabel4");
        jLabel6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(52, 152, 219), 2, true));
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel6.setOpaque(true);
        jPanel3.add(jLabel6);

        add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel4.setPreferredSize(new java.awt.Dimension(1534, 200));

        jLabel1.setText("From:");

        jLabel2.setText("To:");

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/icons8-search-50.png"))); // NOI18N
        jButton1.setText("Search");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/icons8-reset-50.png"))); // NOI18N
        jButton2.setText("Reset");
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/icons8-invoice-50.png"))); // NOI18N
        jButton3.setText("Income Invoice");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/icons8-invoice-50 (1).png"))); // NOI18N
        jButton4.setText("Expense Invoice");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resource/icons8-invoice-50 (2).png"))); // NOI18N
        jButton5.setText("Profit Invoice");
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 910, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(93, 93, 93))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1))
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(jLabel2)
                                .addGap(38, 38, 38))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(jPanel4, java.awt.BorderLayout.PAGE_END);

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 15, 1));
        jPanel1.setLayout(new java.awt.GridLayout(1, 0, 25, 50));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Description", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionBackground(new java.awt.Color(204, 0, 102));
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Description", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setSelectionBackground(new java.awt.Color(204, 0, 102));
        jTable2.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(jTable2);

        jPanel1.add(jScrollPane2);

        jTable3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 50, 24));
        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Description", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable3.setSelectionBackground(new java.awt.Color(204, 0, 102));
        jTable3.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(jTable3);

        jPanel1.add(jScrollPane3);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        filterByDateRange();

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        resetFilters();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {
            // Get selected date range
            java.util.Date startDate = jDateChooser1.getDate();
            java.util.Date endDate = jDateChooser2.getDate();

            if (startDate == null || endDate == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select both start and end dates.");
                return;
            }

            // Convert dates to SQL-compatible format
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            // Database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/nekoya_db?zeroDateTimeBehavior=convertToNull", "root", "Inter@357#%&");

            String reportPath = "src\\Reports\\total_income.jrxml";
            JasperReport jr = JasperCompileManager.compileReport(reportPath);

            java.util.Map<String, Object> parameters = new java.util.HashMap<>();
            parameters.put("START_DATE", sqlStartDate);
            parameters.put("END_DATE", sqlEndDate);

            JasperPrint jp = JasperFillManager.fillReport(jr, parameters, conn);
            JasperViewer.viewReport(jp, false);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        try {
            // Get selected date range
            java.util.Date startDate = jDateChooser1.getDate();
            java.util.Date endDate = jDateChooser2.getDate();

            if (startDate == null || endDate == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select both start and end dates.");
                return;
            }

            // Convert dates to SQL-compatible format
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            // Database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/nekoya_db?zeroDateTimeBehavior=convertToNull", "root", "Inter@357#%&");

            // Load the Jasper report
            String reportPath = "src\\Reports\\expense_invoice.jrxml";
            JasperReport jr = JasperCompileManager.compileReport(reportPath);

            // Create a map for parameters
            java.util.Map<String, Object> parameters = new java.util.HashMap<>();
            parameters.put("START_DATE", sqlStartDate);
            parameters.put("END_DATE", sqlEndDate);

            // Fill the report with data and parameters
            JasperPrint jp = JasperFillManager.fillReport(jr, parameters, conn);
            JasperViewer.viewReport(jp, false);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        try {
            // Get selected date range
            java.util.Date startDate = jDateChooser1.getDate();
            java.util.Date endDate = jDateChooser2.getDate();

            if (startDate == null || endDate == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select both start and end dates.");
                return;
            }

            // Convert dates to SQL-compatible format
            java.sql.Date sqlStartDate = new java.sql.Date(startDate.getTime());
            java.sql.Date sqlEndDate = new java.sql.Date(endDate.getTime());

            // Database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/nekoya_db?zeroDateTimeBehavior=convertToNull", "root", "Inter@357#%&");

            // Load the Jasper report
            String reportPath = "src\\Reports\\profit_invoice.jrxml";
            JasperReport jr = JasperCompileManager.compileReport(reportPath);

            // Create a map for parameters
            java.util.Map<String, Object> parameters = new java.util.HashMap<>();
            parameters.put("START_DATE", sqlStartDate);
            parameters.put("END_DATE", sqlEndDate);

            // Fill the report with data and parameters
            JasperPrint jp = JasperFillManager.fillReport(jr, parameters, conn);
            JasperViewer.viewReport(jp, false);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    // End of variables declaration//GEN-END:variables
}
