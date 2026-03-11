package empmansys;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

import com.toedter.calendar.JDateChooser;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;

public class Addemp extends JFrame implements ActionListener {

    Random ran = new Random();
    int number = ran.nextInt(999999);

    JTextField tname, tfname, taddress, tpnumber, taadhar, tsalary, tdesignation, tmail;
    JComboBox boxEducation, boxgen;
    JLabel tempid;
    JDateChooser tDob, tjoin;

    JButton update, back, clearbtn;

    public Addemp() {

        getContentPane().setBackground(new Color(255, 255, 240));

        JLabel txt = new JLabel("Add New Employee");
        txt.setBounds(350, 20, 400, 40);
        txt.setFont(new Font("Serif", Font.BOLD, 30));
        add(txt);

        JLabel Username = new JLabel("Name: ");
        Username.setBounds(50, 80, 200, 40);
        Username.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(Username);

        tname = new JTextField();
        tname.setBounds(250, 88, 220, 30);
        add(tname);

        JLabel fname = new JLabel("Father Name: ");
        fname.setBounds(50, 130, 200, 40);
        fname.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(250, 138, 220, 30);
        add(tfname);

        JLabel Dob = new JLabel("Date of Birth: ");
        Dob.setBounds(50, 180, 200, 40);
        Dob.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(Dob);

        tDob = new JDateChooser();
        tDob.setBounds(250, 188, 220, 30);
        add(tDob);

        JLabel Mobile = new JLabel("Mobile-No. : ");
        Mobile.setBounds(50, 230, 200, 40);
        Mobile.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(Mobile);

        tpnumber = new JTextField();
        tpnumber.setBounds(250, 238, 220, 30);
        add(tpnumber);

        JLabel addressLabel = new JLabel("Address: ");
        addressLabel.setBounds(50, 280, 200, 40);
        addressLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(addressLabel);

        taddress = new JTextField();
        taddress.setBounds(250, 288, 220, 30);
        add(taddress);

        JLabel adh = new JLabel("Adhar No.: ");
        adh.setBounds(520, 80, 200, 40);
        adh.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(adh);

        taadhar = new JTextField();
        taadhar.setBounds(720, 88, 220, 30);
        add(taadhar);

        JLabel sal = new JLabel("Salary: ");
        sal.setBounds(520, 130, 200, 40);
        sal.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(sal);

        tsalary = new JTextField();
        tsalary.setBounds(720, 138, 220, 30);
        add(tsalary);

        JLabel des = new JLabel("Designation: ");
        des.setBounds(520, 180, 200, 40);
        des.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(des);

        tdesignation = new JTextField();
        tdesignation.setBounds(720, 188, 220, 30);
        add(tdesignation);

        JLabel mail = new JLabel("Email: ");
        mail.setBounds(520, 230, 200, 40);
        mail.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(mail);

        tmail = new JTextField();
        tmail.setBounds(720, 238, 220, 30);
        add(tmail);

        JLabel join = new JLabel("Joining Date: ");
        join.setBounds(520, 280, 200, 40);
        join.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(join);

        tjoin = new JDateChooser();
        tjoin.setBounds(720, 288, 220, 30);
        add(tjoin);

        JLabel gen = new JLabel("Gender: ");
        gen.setBounds(520, 330, 200, 40);
        gen.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(gen);

        String[] items1 = {"Male", "Female", "Other"};
        boxgen = new JComboBox(items1);
        boxgen.setBounds(720, 338, 220, 30);
        add(boxgen);

        JLabel edu = new JLabel("Education: ");
        edu.setBounds(50, 330, 200, 40);
        edu.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(edu);

        String[] items = {"10th", "12th", "Diploma", "B.A", "B.Sc", "B.Com", "BCA", "BBA",
            "B.Tech / B.E", "M.A", "M.Sc", "M.Com", "MCA", "MBA",
            "M.Tech / M.E", "PhD", "Other"};

        boxEducation = new JComboBox(items);
        boxEducation.setBounds(250, 338, 220, 30);
        add(boxEducation);

        JLabel empid = new JLabel("Emp Id: ");
        empid.setBounds(50, 386, 200, 40);
        empid.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(empid);

        tempid = new JLabel("" + number);
        tempid.setBounds(250, 390, 220, 30);
        tempid.setForeground(Color.RED);
        tempid.setFont(new Font("SAN_SERIF", Font.BOLD, 22));
        add(tempid);

        update = new JButton("Save");
        update.setBounds(260, 480, 120, 37);
        update.addActionListener(this);
        add(update);
        getRootPane().setDefaultButton(update);

        clearbtn = new JButton("Clear");
        clearbtn.setBounds(400, 480, 120, 40);
        clearbtn.addActionListener(this);
        add(clearbtn);
     getRootPane().registerKeyboardAction(
        e -> clearbtn.doClick(),
        KeyStroke.getKeyStroke(KeyEvent.VK_D, InputEvent.CTRL_DOWN_MASK),
        JComponent.WHEN_IN_FOCUSED_WINDOW
);
     
        back = new JButton("Back");
        back.setBounds(540, 480, 120, 40);
        back.addActionListener(this);
        add(back);
        getRootPane().registerKeyboardAction(
                e -> back.doClick(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        taadhar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) || taadhar.getText().length() >= 12) {
                    e.consume();
                }
            }
        });

        tpnumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) || tpnumber.getText().length() >= 10) {
                    e.consume();
                }
            }
        });

        tsalary.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                }
                if (c == '.' && tsalary.getText().contains(".")) {
                    e.consume();
                }
            }
        });

        setSize(1000, 600);
        setLocation(300, 50);
        setLayout(null);
        setVisible(true);
    }

    public void clearFields() {
        tname.setText("");
        tfname.setText("");
        tDob.setDate(null);
        tjoin.setDate(null);
        boxgen.setSelectedIndex(-1);
        boxEducation.setSelectedIndex(-1);
        tdesignation.setText("");
        tsalary.setText("");
        tpnumber.setText("");
        tmail.setText("");
        taddress.setText("");
        taadhar.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == update) {
            if (tname.getText().trim().isEmpty()
                    || tfname.getText().trim().isEmpty()
                    || taddress.getText().trim().isEmpty()
                    || tpnumber.getText().trim().isEmpty()
                    || taadhar.getText().trim().isEmpty()
                    || tsalary.getText().trim().isEmpty()
                    || tdesignation.getText().trim().isEmpty()
                    || tmail.getText().trim().isEmpty()
                    || ((JTextField) tDob.getDateEditor().getUiComponent()).getText().trim().isEmpty()
                    || ((JTextField) tjoin.getDateEditor().getUiComponent()).getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(null, "All Fields Are Required!");
                return;
            }
            try {
                conec con = new conec();

                String query = "INSERT INTO employee VALUES ('"
                        + tempid.getText() + "','"
                        + tname.getText() + "','"
                        + tfname.getText() + "','"
                        + ((JTextField) tDob.getDateEditor().getUiComponent()).getText() + "','"
                        + ((JTextField) tjoin.getDateEditor().getUiComponent()).getText() + "','"
                        + boxgen.getSelectedItem() + "','"
                        + boxEducation.getSelectedItem() + "','"
                        + tdesignation.getText() + "','"
                        + tsalary.getText() + "','"
                        + tpnumber.getText() + "','"
                        + tmail.getText() + "','"
                        + taddress.getText() + "','"
                        + taadhar.getText() + "')";

                con.stmt.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Details added successfully");
                new Dashboard();
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        if (e.getSource() == back) {
            new Dashboard();
            setVisible(false);

        }
        if (e.getSource() == clearbtn) {
            clearFields();

        }
    }

    public static void main(String[] args) {
        new Addemp();
    }
}
