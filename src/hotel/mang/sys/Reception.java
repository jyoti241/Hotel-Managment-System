package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception  extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13;
    String pin;
    Reception(String pin) {
        this.pin=pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/rep.png"));
        Image i2 = i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        b1 = new JButton("NEW CUSTOMER FORM");
        b1.setForeground(Color.BLACK);
        b1.setBackground(new Color(206,176,49));
        b1.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b1.setBounds(35,58,350,30);
        b1.addActionListener(this);
        l3.add(b1);


        b2 = new JButton("ROOM");
        b2.setForeground(Color.BLACK);
        b2.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b2.setBackground(new Color(206,176,49));
        b2.setBounds(35,100,350,30);
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("DEPARTMENT");
        b3.setForeground(Color.BLACK);
        b3.setBackground(new Color(206,176,49));
        b3.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b3.setBounds(35,142,350,30);
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("ALL EMP. INFO");
        b4.setForeground(Color.BLACK);
        b4.setBackground(new Color(206,176,49));
        b4.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b4.setBounds(35,184,350,30);
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("CUSTOMER INFO");
        b5.setForeground(Color.BLACK);
        b5.setBackground(new Color(206,176,49));
        b5.setBounds(35,226,350,30);
        b5.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b5.addActionListener(this);
        l3.add(b5);

        b6 = new JButton("MANAGER INFO");
        b6.setForeground(Color.BLACK);
        b6.setBackground(new Color(206,176,49));
        b6.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b6.setBounds(35,268,350,30);
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("CHECK OUT");
        b7.setForeground(Color.BLACK);
        b7.setBackground(new Color(206,176,49));
        b7.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b7.setBounds(35,310,350,30);
        b7.addActionListener(this);
        l3.add(b7);

        b8 = new JButton("UPDATE CHECK-IN DETAILS");
        b8.setForeground(Color.BLACK);
        b8.setBackground(new Color(206,176,49));
        b8.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b8.setBounds(35,352,350,30);
        b8.addActionListener(this);
        l3.add(b8);

        b9= new JButton("UPDATE ROOM STATUS");
        b9.setForeground(Color.BLACK);
        b9.setBackground(new Color(206,176,49));
        b9.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b9.setBounds(35,394,350,30);
        b9.addActionListener(this);
        l3.add(b9);

        b10= new JButton("PICKUP SERVICE");
        b10.setForeground(Color.BLACK);
        b10.setBackground(new Color(206,176,49));
        b10.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b10.setBounds(35,436,350,30);
        b10.addActionListener(this);
        l3.add(b10);

        b11 = new JButton("SEARCH ROOM");
        b11.setForeground(Color.BLACK);
        b11.setBackground(new Color(206,176,49));
        b11.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b11.setBounds(35,478,350,30);
        b11.addActionListener(this);
        l3.add(b11);

        b12 = new JButton("LOG OUT");
        b12.setForeground(Color.BLACK);
        b12.setBackground(new Color(206,176,49));
        b12.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b12.setBounds(28,720,140,45);
        b12.addActionListener(this);
        l3.add(b12);

        b13 = new JButton("BACK");
        b13.setForeground(Color.BLACK);
        b13.setFont(new Font("Baskerville Old Face",Font.BOLD,20));
        b13.setBackground(new Color(206,176,49));
        b13.setBounds(244,720,140,45);
        b13.addActionListener(this);
        l3.add(b13);

        setLayout(null);
        setSize(1950,1590);
        setBackground(new Color(0,0,0));
        setLocation(0,0);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==b1){
            new NewCustomer(pin);
        }else if (e.getSource()==b2) {
            new Room(pin);
        } else if (e.getSource()==b3) {
            new Department(pin);
        } else if (e.getSource()==b4) {
            new Employee(pin);
        } else if (e.getSource()==b5) {
            new CustomerInfo(pin);
        } else if (e.getSource()==b6) {
            new ManagerInfo(pin);
        }else if (e.getSource()==b7) {
            new CheckOut(pin);
        }else if (e.getSource()==b8) {
            new UpdateCheck(pin);
        }else if (e.getSource()==b9) {
            new UpdateRoom(pin);
        }else if (e.getSource()==b10) {
            new PickUp(pin);
        }else if (e.getSource()==b11) {
            new SearchRoom(pin);
        }else if(e.getSource()==b12){
            System.exit(500);
        }else if(e.getSource()==b13) {
            new Dashboard();
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new Reception("");
    }

}

