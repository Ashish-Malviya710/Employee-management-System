package empmansys;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.table.DefaultTableModel;

public class View extends JFrame implements ActionListener {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;
    JButton searchBtn, refreshBtn, deleteBtn, backbtn;

    View() { 

        setTitle("Employee Management System");
        getContentPane().setBackground(new Color(255, 255, 240));
        setLayout(null);

        JLabel heading = new JLabel("Employee Details");
        heading.setBounds(350, 10, 400, 30);
        heading.setFont(new Font("Serif", Font.BOLD, 28));
        add(heading);

        JLabel searchLabel = new JLabel("Search Emp ID:");
        searchLabel.setBounds(50, 60, 120, 25);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(170, 60, 150, 25);
        add(searchField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(340, 60, 100, 25);
        searchBtn.addActionListener(this);
        add(searchBtn);
        getRootPane().setDefaultButton(searchBtn);

        refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(460, 60, 100, 25);
        refreshBtn.addActionListener(this);
        add(refreshBtn);
         add(refreshBtn);
        getRootPane().registerKeyboardAction(
                e -> loadData(),
                KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(580, 60, 100, 25);
        deleteBtn.addActionListener(this);
        add(deleteBtn);
          getRootPane().registerKeyboardAction(
    e -> deleteBtn.doClick(),
    KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
    JComponent.WHEN_IN_FOCUSED_WINDOW
);

        backbtn = new JButton("Back");
        backbtn.setBounds(850, 520, 100, 25);
        backbtn.addActionListener(this);
        add(backbtn);
         getRootPane().registerKeyboardAction(
    e -> backbtn.doClick(),
    KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
    JComponent.WHEN_IN_FOCUSED_WINDOW
         );

        String[] columns = {
            "Emp ID", "Name", "Father Name", "DOB",
            "Join Date", "Gender", "Education",
            "Designation", "Salary", "Mobile No",
            "Email", "Address", "Aadhar No"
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

        loadData();

        setSize(1000, 600);
        setLocation(200, 50);
        setVisible(true);
    }

    public void loadData() {
        try {
            model.setRowCount(0);

            conec con = new conec();
            ResultSet rs = con.stmt.executeQuery("select * from employee");
            table.setModel(model);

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

   public void searchEmployee(String emp_id) {
    try {
        model.setRowCount(0);

        conec con = new conec();

        ResultSet rs = con.stmt.executeQuery(
                "select * from employee where emp_id LIKE '%" + emp_id + "%'");

        boolean found = false;

        while (rs.next()) {
            found = true;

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

        if (!found) {
            JOptionPane.showMessageDialog(this, "Employee Not Found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void deleteEmployee() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select employee to delete");
            return;
        }

        String emp_id = model.getValueAt(selectedRow, 0).toString();

        try {
            conec con = new conec();
            con.stmt.executeUpdate("delete from employee where emp_id = '" + emp_id + "'");

            JOptionPane.showMessageDialog(this, "Employee Deleted Successfully");
            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchBtn) {
            String emp_id = searchField.getText();
            searchEmployee(emp_id);
        }

        if (e.getSource() == refreshBtn) {
            searchField.setText("");
            loadData();
        }

        if (e.getSource() == deleteBtn) {
            deleteEmployee();
        }
        if (e.getSource() == backbtn) {
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new View();
    }
}