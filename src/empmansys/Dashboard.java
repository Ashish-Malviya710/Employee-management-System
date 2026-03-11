package empmansys;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class Dashboard extends JFrame implements ActionListener {

    JLabel totalLabel;
    JButton viewBtn, refreshBtn, updateBtn, addBtn, back, removebtn, prebtn;

    Dashboard() {

        setTitle("Employee Management Dashboard");
        setSize(1000, 600);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(new Color(232,236,239));

        JLabel heading = new JLabel("Employee Management Dashboard");
        heading.setBounds(230, 20, 600, 40);
        heading.setFont(new Font("Serif", Font.BOLD, 30));
        add(heading);

        JPanel card = new JPanel();
        card.setBounds(70,90,200,60);
        card.setBackground(new Color(52,152,219));
        card.setLayout(null);
        add(card);

        JLabel title = new JLabel("Total Employees");
        title.setBounds(30,5,150,20);
        title.setForeground(Color.WHITE);
        card.add(title);

        totalLabel = new JLabel();
        totalLabel.setBounds(60,25,120,30);
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        card.add(totalLabel);

        viewBtn = new JButton("View Employees");
        viewBtn.setBounds(70, 170, 200, 40);
        viewBtn.setBackground(new Color(46,204,113));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFocusPainted(false);
        viewBtn.addActionListener(this);
        add(viewBtn);

        addBtn = new JButton("Add Employee");
        addBtn.setBounds(70, 220, 200, 40);
        addBtn.setBackground(new Color(52,152,219));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.addActionListener(this);
        add(addBtn);

        removebtn = new JButton("Remove Employee");
        removebtn.setBounds(70, 270, 200, 40);
        removebtn.setBackground(new Color(231,76,60));
        removebtn.setForeground(Color.WHITE);
        removebtn.setFocusPainted(false);
        removebtn.addActionListener(this);
        add(removebtn);

        updateBtn = new JButton("Update Details");
        updateBtn.setBounds(70, 320, 200, 40);
        updateBtn.setBackground(new Color(241,196,15));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);
        updateBtn.addActionListener(this);
        add(updateBtn);

        prebtn = new JButton("Previous Records");
        prebtn.setBounds(70, 370, 200, 40);
        prebtn.setBackground(new Color(155,89,182));
        prebtn.setForeground(Color.WHITE);
        prebtn.setFocusPainted(false);
        prebtn.addActionListener(this);
        add(prebtn);

        refreshBtn = new JButton("Refresh Count");
        refreshBtn.setBounds(70, 420, 200, 40);
        refreshBtn.setBackground(new Color(26,188,156));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.addActionListener(this);
        add(refreshBtn);

        back = new JButton("Back");
        back.setBounds(70, 470, 200, 40);
        back.setBackground(new Color(52,73,94));
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashh.png"));
        Image i2 = i1.getImage().getScaledInstance(500, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 130, 500, 350);
        add(image);

        getRootPane().registerKeyboardAction(
                e -> new View(),
                KeyStroke.getKeyStroke(KeyEvent.VK_V, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> new Addemp(),
                KeyStroke.getKeyStroke(KeyEvent.VK_A, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> new RemoveEmployee(),
                KeyStroke.getKeyStroke(KeyEvent.VK_R, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> new Update(),
                KeyStroke.getKeyStroke(KeyEvent.VK_U, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> new RemovedRecords(),
                KeyStroke.getKeyStroke(KeyEvent.VK_P, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> loadTotalEmployees(),
                KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        getRootPane().registerKeyboardAction(
                e -> back.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        loadTotalEmployees();

        setVisible(true);
    }

    public void loadTotalEmployees() {
        try {
            conec con = new conec();
            ResultSet rs = con.stmt.executeQuery("select count(*) from employee");

            if (rs.next()) {
                totalLabel.setText(String.valueOf(rs.getInt(1)));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == viewBtn) {
            new View();
            setVisible(false);
        }

        if (e.getSource() == addBtn) {
            new Addemp();
            setVisible(false);
        }

        if (e.getSource() == removebtn) {
            new RemoveEmployee();
            setVisible(false);
        }

        if (e.getSource() == updateBtn) {
            new Update();
            setVisible(false);
        }

        if (e.getSource() == prebtn) {
            new RemovedRecords();
            setVisible(false);
        }

        if (e.getSource() == refreshBtn) {
            loadTotalEmployees();
        }

        if (e.getSource() == back) {
            new login();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}