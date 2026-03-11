package empmansys;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Update extends JFrame implements ActionListener {

    JTextField searchField;
    JTextField tname, tfather, tdob, tjoin, tgender,
               teducation, tdesignation, tsalary,
               tmobile, temail, taddress, tadhar;

    JButton searchBtn, updateBtn, backbtn, clearbtn;
   

    Update() {

        setTitle("Update Employee");
        getContentPane().setBackground(new Color(255, 255, 240));
        setLayout(null);

        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(300, 10, 400, 30);
        heading.setFont(new Font("Serif", Font.BOLD, 26));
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
         getRootPane().registerKeyboardAction(
                e -> searchBtn.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );


        int y = 120;

        tname = createField("Name:", 50, y);
        tfather = createField("Father Name:", 50, y += 40);
        tdob = createField("DOB:", 50, y += 40);
        tjoin = createField("Join Date:", 50, y += 40);
        tgender = createField("Gender:", 50, y += 40);
        teducation = createField("Education:", 50, y += 40);

        tdesignation = createField("Designation:", 500, 120);
        tsalary = createField("Salary:", 500, 160);
        tmobile = createField("Mobile No:", 500, 200);
        temail = createField("Email:", 500, 240);
        taddress = createField("Address:", 500, 280);
        tadhar = createField("Aadhar No:", 500, 320);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(300, 420, 120, 35);
        updateBtn.addActionListener(this);
        add(updateBtn);
        getRootPane().registerKeyboardAction(
                e -> updateBtn.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_U, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );


        backbtn = new JButton("back");
        backbtn.setBounds(440, 420, 120, 35);
        backbtn.addActionListener(this);
        add(backbtn);
           getRootPane().registerKeyboardAction(
                e -> backbtn.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

    
        clearbtn = new JButton("clear");
        clearbtn.setBounds(580, 420, 120, 35);
        clearbtn.addActionListener(this);
        add(clearbtn);
      getRootPane().registerKeyboardAction(
        e -> clearbtn.doClick(),
        KeyStroke.getKeyStroke(KeyEvent.VK_D, InputEvent.CTRL_DOWN_MASK),
        JComponent.WHEN_IN_FOCUSED_WINDOW
);
           



        setSize(1000, 550);
        setLocation(200, 50);
        setVisible(true);
    }

    private JTextField createField(String label, int x, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(x, y, 120, 25);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(x + 130, y, 180, 25);
        add(tf);

        return tf;
    }

    public void searchEmployee(String emp_id) {

        if (emp_id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter Employee ID");
            return;
        }

        try {
            conec con = new conec();

            String query = "SELECT * FROM employee WHERE emp_id=?";
            PreparedStatement ps = con.connection.prepareStatement(query);
            ps.setString(1, emp_id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                tname.setText(rs.getString("name"));
                tfather.setText(rs.getString("father_name"));
                tdob.setText(rs.getString("dob"));
                tjoin.setText(rs.getString("join_date"));
                tgender.setText(rs.getString("gender"));
                teducation.setText(rs.getString("education"));
                tdesignation.setText(rs.getString("designation"));
                tsalary.setText(rs.getString("salary"));
                tmobile.setText(rs.getString("mobile_no"));
                temail.setText(rs.getString("email"));
                taddress.setText(rs.getString("address"));
                tadhar.setText(rs.getString("adhar_no"));
            } else {
                JOptionPane.showMessageDialog(this, "Employee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE =================
    public void updateEmployee(String emp_id) {

        if (emp_id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Search Employee First");
            return;
        }

        // Required field check
        if (tname.getText().isEmpty() || tfather.getText().isEmpty() ||
            tdob.getText().isEmpty() || tjoin.getText().isEmpty() ||
            tgender.getText().isEmpty() || teducation.getText().isEmpty() ||
            tdesignation.getText().isEmpty() || tsalary.getText().isEmpty() ||
            tmobile.getText().isEmpty() || temail.getText().isEmpty() ||
            taddress.getText().isEmpty() || tadhar.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "All Fields Are Required!");
            return;
        }

        // Mobile validation
        if (!tmobile.getText().matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Mobile Number must be 10 digits!");
            return;
        }

        // Aadhar validation
        if (!tadhar.getText().matches("\\d{12}")) {
            JOptionPane.showMessageDialog(this, "Aadhar Number must be 12 digits!");
            return;
        }

        // Salary validation
        if (!tsalary.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Salary must be numeric!");
            return;
        }

        try {
            conec con = new conec();

            String query = "UPDATE employee SET name=?, father_name=?, dob=?, join_date=?, gender=?, education=?, designation=?, salary=?, mobile_no=?, email=?, address=?, adhar_no=? WHERE emp_id=?";

            PreparedStatement ps = con.connection.prepareStatement(query);

            ps.setString(1, tname.getText());
            ps.setString(2, tfather.getText());
            ps.setString(3, tdob.getText());
            ps.setString(4, tjoin.getText());
            ps.setString(5, tgender.getText());
            ps.setString(6, teducation.getText());
            ps.setString(7, tdesignation.getText());
            ps.setString(8, tsalary.getText());
            ps.setString(9, tmobile.getText());
            ps.setString(10, temail.getText());
            ps.setString(11, taddress.getText());
            ps.setString(12, tadhar.getText());
            ps.setString(13, emp_id);

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Employee Updated Successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Update Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void clearFields() {
    tname.setText("");
    tfather.setText("");
    tdob.setText("");
    tjoin.setText("");
    tgender.setText("");
    teducation.setText("");
    tdesignation.setText("");
    tsalary.setText("");
    tmobile.setText("");
    temail.setText("");
    taddress.setText("");
    tadhar.setText("");
}

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchBtn) {
            searchEmployee(searchField.getText().trim());
        }

        if (e.getSource() == updateBtn) {
            updateEmployee(searchField.getText().trim());
        }
          if (e.getSource() == backbtn) {
            new Dashboard();
             setVisible(false);
        }
        if (e.getSource() == clearbtn) {
            clearFields();
        }
    }

    public static void main(String[] args) {
        new Update();
    }
}