package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {
    String pin;
    Room(String pin) {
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

        try{
            Database c = new Database();
            String RoomInfo = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(RoomInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e ){
            e.printStackTrace();
        }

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


        JLabel room = new JLabel("Room No.");
        room.setBounds(20,10,150,19);
        room.setForeground(Color.BLACK);
        room.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(room);


        JLabel availability = new JLabel("Availability");
        availability.setBounds(300,10,150,19);
        availability.setForeground(Color.BLACK);
        availability.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(availability);

        JLabel Clean = new JLabel("Clean Status");
        Clean.setBounds(600,10,150,19);
        Clean.setForeground(Color.BLACK);
        Clean.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Clean);


        JLabel Price = new JLabel("Price");
        Price.setBounds(800,10,150,19);
        Price.setForeground(Color.BLACK);
        Price.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Price);

        JLabel Bed = new JLabel("Bed Type");
        Bed.setBounds(1020,10,150,19);
        Bed.setForeground(Color.BLACK);
        Bed.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Bed);

        setLayout(null);
        setSize(1280,755 );
        setBackground(new Color(0, 0, 0));
        setLocation(120, 50);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Room("");
    }
}
