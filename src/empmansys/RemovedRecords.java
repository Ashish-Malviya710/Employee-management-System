package empmansys;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RemovedRecords extends JFrame implements ActionListener {

    JButton backbtn, deleteAllBtn;
    JTable table;
    DefaultTableModel model;

    RemovedRecords() {

        setTitle("Previous Removed Employees");
        setSize(1000, 600);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Previous Removed Employee Records");
        heading.setFont(new Font("Serif", Font.BOLD, 26));
        heading.setBounds(250, 20, 600, 40);
        add(heading);

        backbtn = new JButton("Back");
        backbtn.setBounds(40, 520, 100, 30);
        backbtn.addActionListener(this);
        add(backbtn);
         getRootPane().registerKeyboardAction(
                e -> backbtn.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        // DELETE ALL BUTTON
        deleteAllBtn = new JButton("Delete All Records");
        deleteAllBtn.setBounds(780, 520, 180, 30);
        deleteAllBtn.addActionListener(this);
        deleteAllBtn.setBackground(Color.RED);
        deleteAllBtn.setForeground(Color.WHITE);
        add(deleteAllBtn);
        getRootPane().registerKeyboardAction(
    e -> deleteAllBtn.doClick(),
    KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
    JComponent.WHEN_IN_FOCUSED_WINDOW
);

        String[] columns = {
            "Emp ID", "Name", "Father Name", "DOB", "Join Date",
            "Gender", "Education", "Designation", "Salary",
            "Mobile No", "Email", "Address", "Aadhar No"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(150);
        }

        JScrollPane scrollPane = new JScrollPane(
                table,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS
        );

        scrollPane.setBounds(20, 100, 950, 400);
        add(scrollPane);

        loadRemovedEmployees();

        setVisible(true);
    }

    private void loadRemovedEmployees() {
        try {
            conec con = new conec();

            String query = "SELECT * FROM removed_employee";
            PreparedStatement ps = con.connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("emp_id"),
                        rs.getString("name"),
                        rs.getString("father_name"),
                        rs.getString("dob"),
                        rs.getString("join_date"),
                        rs.getString("gender"),
                        rs.getString("education"),
                        rs.getString("designation"),
                        rs.getString("salary"),
                        rs.getString("mobile_no"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("adhar_no")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE ALL METHOD
    private void deleteAllRecords() {

        int confirm = JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to delete ALL records permanently?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                conec con = new conec();

                String query = "DELETE FROM removed_employee";
                PreparedStatement ps = con.connection.prepareStatement(query);
                ps.executeUpdate();

                model.setRowCount(0); // Clear table

                JOptionPane.showMessageDialog(null, "All records deleted successfully!");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == backbtn) {
            new Dashboard();
            setVisible(false);
        }

        if (e.getSource() == deleteAllBtn) {
            deleteAllRecords();
        }
    }

    public static void main(String[] args) {
        new RemovedRecords();
    }
}