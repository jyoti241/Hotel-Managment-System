package hotel.mang.sys;



import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame {
    String pin;
    CustomerInfo(String pin){
        this.pin=pin;

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1280, 750);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(20,30,1200,642);
        table.setBackground(new Color(250,239,230));
        table.setForeground(Color.BLACK);
        panel.add(table);


        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 30, 1200, 642);
        panel.add(scrollPane);

        try {

            Database c = new Database();
            String q = "select * from Customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e ){
            e.printStackTrace();
        }

        JLabel id = new JLabel("ID");
        id.setBounds(31,11,100,20);
        id.setForeground(Color.BLACK);
        id.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(id);

        JLabel number = new JLabel("Number");
        number.setBounds(180,11,100,20);
        number.setForeground(Color.BLACK);
        number.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(number);

        JLabel name = new JLabel("Name");
        name.setBounds(330,11,100,20);
        name.setForeground(Color.BLACK);
        name.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(name);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(480,11,100,20);
        gender.setForeground(Color.BLACK);
        gender.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(gender);

        JLabel country = new JLabel("Country");
        country.setBounds(630,11,100,20);
        country.setForeground(Color.BLACK);
        country.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(country);

        JLabel room = new JLabel("Room");
        room.setBounds(800,11,100,20);
        room.setForeground(Color.BLACK);
        room.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(room);

        JLabel Time = new JLabel("CI Time");
        Time.setBounds(950,11,100,20);
        Time.setForeground(Color.BLACK);
        Time.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Time);

        JLabel Deposit = new JLabel("Deposit");
        Deposit.setBounds(1080,11,100,20);
        Deposit.setForeground(Color.BLACK);
        Deposit.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Deposit);

        JButton back = new JButton("Back");
        back.setBounds(560,675,158,40);
        back.setForeground(new Color(206,176,49));
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setLayout(null);
        setSize(1280,755 );
        setBackground(new Color(0, 0, 0));
        setLocation(120, 50);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CustomerInfo("");
    }
}



