package empmansys;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RemoveEmployee extends JFrame implements ActionListener {

    JTextField empIdField;
    JButton searchBtn, deleteBtn, backbtn;

    JTable table;
    DefaultTableModel model;

    RemoveEmployee() {

        setSize(1000, 600);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel heading = new JLabel("Remove Employee");
        heading.setFont(new Font("Serif", Font.BOLD, 30));
        heading.setBounds(360, 20, 500, 40);
        add(heading);

        JLabel idLabel = new JLabel("Enter Employee ID:");
        idLabel.setBounds(250, 90, 150, 30);
        add(idLabel);

        empIdField = new JTextField();
        empIdField.setBounds(400, 90, 180, 30);
        add(empIdField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(600, 90, 100, 30);
        searchBtn.addActionListener(this);
        add(searchBtn);
        getRootPane().setDefaultButton(searchBtn);
        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(380, 520, 150, 40);
        deleteBtn.addActionListener(this);
        add(deleteBtn);
     getRootPane().registerKeyboardAction(
    e -> deleteBtn.doClick(),
    KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
    JComponent.WHEN_IN_FOCUSED_WINDOW
);
        backbtn = new JButton("Back");
        backbtn.setBounds(40, 520, 100, 30);
        backbtn.addActionListener(this);
        add(backbtn);
          getRootPane().registerKeyboardAction(
    e -> backbtn.doClick(),
    KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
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

        scrollPane.setBounds(20, 150, 950, 350);
        add(scrollPane);

        setVisible(true);
    }

    private void searchEmployee(String empId) {

        if (empId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Employee ID");
            return;
        }

        model.setRowCount(0); // clear old data

        try {
            conec con = new conec();

            String query = "SELECT * FROM employee WHERE emp_id=?";
            PreparedStatement ps = con.connection.prepareStatement(query);
            ps.setString(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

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

            } else {
                JOptionPane.showMessageDialog(this, "Employee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteEmployee(String empId) {

        if (empId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Search Employee First");
            return;
        }

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No Employee Selected");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this employee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
        conec con = new conec();
        String insertQuery = "INSERT INTO removed_employee SELECT * FROM employee WHERE emp_id=?";
        PreparedStatement ps1 = con.connection.prepareStatement(insertQuery);
        ps1.setString(1, empId);
        ps1.executeUpdate();

        // 2️⃣ Delete from main employee table
        String deleteQuery = "DELETE FROM employee WHERE emp_id=?";
        PreparedStatement ps2 = con.connection.prepareStatement(deleteQuery);
        ps2.setString(1, empId);

        int result = ps2.executeUpdate();

        if (result > 0) {
            JOptionPane.showMessageDialog(this, "Employee Removed Successfully");
            model.setRowCount(0);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchBtn) {
            searchEmployee(empIdField.getText().trim());
        }

        if (e.getSource() == deleteBtn) {
            deleteEmployee(empIdField.getText().trim());
        }
        if (e.getSource() == backbtn) {
           new Dashboard();
           setVisible(false);
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
