package empmansys;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

public class login extends JFrame implements ActionListener {

    JTextField tusername;
    JPasswordField tpassword;
    JButton login, back;

    public login() {
        JLabel txt = new JLabel("Login");
        txt.setBounds(230, 40, 200, 70);
        txt.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(txt);
        JLabel Username = new JLabel("Username :");
        Username.setBounds(80, 113, 200, 40);
        Username.setFont(new Font("Arial", Font.BOLD, 16));
        add(Username);
        tusername = new JTextField();
        tusername.setBounds(180, 120, 200, 30);
        add(tusername);
        JLabel Password = new JLabel("Password :");
        Password.setBounds(80, 164, 200, 40);
        Password.setFont(new Font("Arial", Font.BOLD, 16));
        add(Password);
        tpassword = new JPasswordField();
        tpassword.setBounds(180, 170, 200, 30);
        add(tpassword);
        login = new JButton("Login");
        login.setBounds(180, 230, 90, 35);
        login.setBackground(Color.BLUE);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        getRootPane().setDefaultButton(login);
        back = new JButton("Back");
        back.setBounds(290, 230, 90, 35);
        back.setBackground(Color.BLUE);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        getRootPane().registerKeyboardAction(
                e -> back.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/emp.png"));
        Image i22 = i11.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        JLabel image1 = new JLabel(new ImageIcon(i22));
        image1.setBounds(480, 30, 450, 450);
        add(image1);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/print.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 600, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(0, 0, 1000, 600);
        add(image);
        setSize(1000, 600);
        setLocation(200, 50);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login) {
            try {

                String user = tusername.getText();
                String pass = String.valueOf(tpassword.getPassword());  // corrected

                conec con = new conec();

                String query
                        = "select * from login where Username = '" + user
                        + "' and Password = '" + pass + "'";

                ResultSet resultSet = con.stmt.executeQuery(query);

                if (resultSet.next()) {
                    setVisible(false);
                    new Dashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == back) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new login();
    }
}
