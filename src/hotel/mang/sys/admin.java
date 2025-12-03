package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin extends JFrame implements ActionListener {
    String pin;

    JButton add_Employee, add_Room, add_Drivers, logout, back;

    admin(String pin) {
        this.pin = pin;
        add_Employee = new JButton( "ADD EMPLOYEE");
        add_Employee.setBounds(80,360,360,40);
        add_Employee.setBackground(new Color(243,212,183));
        add_Employee.setForeground(Color.BLACK);
        add_Employee.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        add_Employee.addActionListener(this);
        add(add_Employee);

        add_Room = new JButton( "ADD ROOM");
        add_Room.setBounds(960,340,360,40);
        add_Room.setBackground(new Color(243,212,183));
        add_Room.setForeground(Color.BLACK);
        add_Room.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        add_Room.addActionListener(this);
        add(add_Room);

        add_Drivers = new JButton( "ADD DRIVERS");
        add_Drivers.setBounds(500,660,360,40);
        add_Drivers.setBackground(new Color(243,212,183));
        add_Drivers.setForeground(Color.BLACK);
        add_Drivers.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        add_Drivers.addActionListener(this);
        add(add_Drivers);

        logout = new JButton( "Logout");
        logout.setBounds(1100,650,158,40);
        logout.setForeground(new Color(206,176,49));
        logout.setBackground(Color.BLACK);
        logout.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        logout.addActionListener(this);
        add(logout);

        back = new JButton( "Back");
        back.setBounds(1260,650,158,40);
        back.setForeground(new Color(206,176,49));
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/admi.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1450, 730);
        add(l3);

        setLayout(null);
        setSize(1450, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(50, 25);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == add_Employee){
            new AddEmployee();
        } else if (e.getSource() == add_Room) {
            new AddRoom();
        } else if (e.getSource() ==  add_Drivers) {
            new addDriver();
        } else if (e.getSource() == logout){
            System.exit(102);
        } else if (e.getSource() == back) {
            new Dashboard();
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new admin("");
    }
}

