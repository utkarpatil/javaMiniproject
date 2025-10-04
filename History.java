package microproject;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class History extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(History.class.getName());
    private int currentUserId; // store logged in user id

    // Constructor when you pass user id
    public History(int userId) {
        initComponents();
        this.currentUserId = userId;
        loadHistory();
    }

    // Empty constructor (for NetBeans preview only)
    public History() {
        initComponents();
    }

    private void loadHistory() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Date");
        model.addColumn("Transport (km)");
        model.addColumn("Electricity (kWh)");
        model.addColumn("Food Type");
        model.addColumn("Waste (kg)");
        model.addColumn("Footprint (kg CO2)");

        try {
            Connection con = DBconnection.getConnection(); // ✅ use your DBconnection class
            String query = "SELECT activity_date, transport_km, electricity_kwh, food_type, waste_kg, footprint " +
                           "FROM activities WHERE user_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, currentUserId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getDate("activity_date"),
                    rs.getDouble("transport_km"),
                    rs.getDouble("electricity_kwh"),
                    rs.getString("food_type"),
                    rs.getDouble("waste_kg"),
                    rs.getDouble("footprint")
                });
            }

            jTable1.setModel(model);

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading history: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Date", "Transport", "Electricity", "Food", "Waste", "Footprint"}
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
        );

        pack();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new History(1).setVisible(true)); // demo with user_id = 1
    }

    // Variables declaration                     
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration                 
}
