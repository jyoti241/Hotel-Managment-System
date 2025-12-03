package hotel.mang.sys;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {
    JButton add,rec;
    Dashboard(){
        super("HOTEL MANAGEMENT SYSTEM");

        rec = new JButton("RECEPTION");
        rec.setBounds(154,631,254,60);
        rec.setFont(new Font("Baskerville Old Face", Font.BOLD,32));
        rec.setBackground(new Color(207, 170, 92));
        rec.setForeground(Color.black);
        rec.addActionListener(this);
        add(rec);

        add = new JButton("ADMIN");
        add.setBounds(961,631,189,60);
        add.setFont(new Font("Baskerville Old Face", Font.BOLD,35));
        add.setBackground(new Color(207, 170, 92));
        add.setForeground(Color.black);
        add.addActionListener(this);
        add(add);


        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icon/das.png") );
        Image i2 = i1.getImage().getScaledInstance(1340, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);


        setLocation(80,10);
        setSize(1350,850);
        setVisible(true);
        setLayout(null);
        getContentPane().setBackground(new Color(0,0,0));

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==rec){
            new Reception("");
            setVisible(false);
        }else {
            new login2();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
