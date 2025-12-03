

package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;

public class splash extends JFrame  {
    splash () {
        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icon/splsh.gif") );
        Image i2 = i1.getImage().getScaledInstance(980, 760, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        setLocation(250,10);
        setSize(1010,800);
        getContentPane().setBackground(new Color(0,0,0));
        setVisible(true);
        setLayout(null);

        try {
            Thread.sleep(5000);
            new login();
            setVisible(false);

        }catch (Exception e){
            e.printStackTrace() ;
        }

    }

    public static void main(String []args){
        new splash();
    }

}