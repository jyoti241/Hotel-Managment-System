package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame implements ActionListener{
    JTextField roomNum ;
    Choice customer;
    String pin;
    CheckOut(String pin) {
        this.pin = pin;
        JPanel panel = new JPanel();
        panel.setBounds(30,110,830,600);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JLabel UserId = new JLabel("Customer Id");
        UserId.setBounds(10,120,317,45);
        UserId.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        UserId.setForeground(Color.BLACK);
        panel.add(UserId);

        Choice Customer = new Choice();
        Customer.setBackground(new Color(255,243,238));
        Customer.setBounds(350,120,400,40);
        Customer.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        panel.add(Customer);

        JLabel roomNum = new JLabel("Room Number");
        roomNum.setBounds(10,170,317,45);
        roomNum.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        roomNum.setForeground(Color.BLACK);
        panel.add(roomNum);

        JLabel labelRoomnumber = new JLabel();
        labelRoomnumber.setBounds(350,170,400,40);
        labelRoomnumber.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        labelRoomnumber.setForeground(Color.BLACK);
        panel.add(labelRoomnumber);

        JLabel checkintime = new JLabel("Check-In Time");
        checkintime.setBounds(10,220,317,45);
        checkintime.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        checkintime.setForeground(Color.BLACK);
        panel.add(checkintime);

        JLabel labelcheckintime = new JLabel();
        labelcheckintime.setBounds(350,220,400,35);
        labelcheckintime.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        labelcheckintime.setForeground(Color.BLACK);
        panel.add(labelcheckintime);

        JLabel checkouttime = new JLabel("Check-Out Time");
        checkouttime.setBounds(10,270,317,45);
        checkouttime.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        checkouttime.setForeground(Color.BLACK);
        panel.add(checkouttime);

        Date date = new Date();

        JLabel labelcheckouttime = new JLabel(""+date);
        labelcheckouttime.setBounds(350,270,400,35);
        labelcheckouttime.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        labelcheckouttime.setForeground(Color.BLACK);
        panel.add(labelcheckouttime);


        try{
            Database c = new Database();
            ResultSet resultSet = c.statement.executeQuery("select * from customer");
            while (resultSet.next()){
                Customer.add(resultSet.getString("Number"));
            }
        }catch (Exception E){
            E.printStackTrace();
        }

        JButton checkOut = new JButton(" Check-Out");
        checkOut.setBounds(100,450,250,40);
        checkOut.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        checkOut.setForeground(new Color(206,176,49));
        checkOut.setBackground(Color.BLACK);
        panel.add(checkOut);
        checkOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Database cv = new Database();
                    cv.statement.executeUpdate("delete from customer where Number = '"+Customer.getSelectedItem()+"'");
                    cv.statement.executeUpdate("update room set Availability = 'Available' where Roomnumber = '"+labelRoomnumber.getText()+"'");
                    JOptionPane.showMessageDialog(null, "Done");
                    setVisible(false);
                }catch (Exception E ){
                    E.printStackTrace();
                }
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(560,450,158,40);
        check.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        check.setForeground(new Color(206,176,49));
        check.setBackground(Color.BLACK);
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Database c = new Database();
                try{
                    ResultSet resultSet = c.statement.executeQuery("select * from customer where Number = '"+Customer.getSelectedItem()+"'");
                    while (resultSet.next()){
                        labelRoomnumber.setText(resultSet.getString("Room"));
                        labelcheckintime.setText(resultSet.getString("Checktime"));
                    }
                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(360,450,158,40);
        back.setForeground(new Color(206,176,49));
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/checkout.jpg"));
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

    }
    public static void main(String[] args) {
        new CheckOut("");
    }
}


