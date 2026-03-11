package empmansys;
import java.awt.Image;
import javax.swing.*;

public class splash extends JFrame  {

    splash(){
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/firstpage.png"));
        Image i2 = i1.getImage().getScaledInstance(1000, 600, Image.SCALE_DEFAULT);
         ImageIcon i3 = new ImageIcon(i2);
         JLabel image = new JLabel(i3);
         image.setBounds(0, 0, 980, 580);
         add(image);
        setSize(1000 ,600);
        setLocation(200, 50);
        setLayout(null);
        setVisible(true);

        try {
            Thread.sleep(2000);
             setVisible(false);
             new login();
            
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new splash();
        
    }
}
