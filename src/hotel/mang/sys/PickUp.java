package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class PickUp extends JFrame {
    String pin;
    PickUp(String pin) {
        this.pin=pin;


        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1450, 750);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);

        add(panel); ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/pikup.gif"));
        Image i2 = i1.getImage().getScaledInstance(400, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(810, 5, 400, 200);
        panel.add(l3);

        JLabel pus = new JLabel("Pick Up Service");
        pus.setBounds(190,43,900,105);
        pus.setForeground(Color.black);
        pus.setFont(new Font("Baskerville Old Face", Font.BOLD, 60));
        panel.add(pus);

        JLabel TOC = new JLabel("Type of Car");
        TOC.setBounds(120,140,250,45);
        TOC.setForeground(Color.black);
        TOC.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(TOC);

        Choice c = new Choice();
        c.add("Maruti Swift");
        c.add("Hyundai Creta");
        c.add("Toyota Innova");
        c.add("Honda City");
        c.add("Ford EcoSport");
        c.add("Tata Nexon");
        c.add("Mahindra XUV300");
        c.add("Renault Duster");
        c.add("Kia Seltos");
        c.add("Nissan Kicks");
        c.add("Skoda Kushaq");
        c.add("Volkswagen Taigun");
        c.add("Honda Amaze");
        c.add("Maruti Baleno");
        c.add("Toyota Fortuner");
        c.add("Hyundai Venue");
        c.add("Tata Harrier");
        c.add("Ford Endeavour");
        c.add("Mahindra Thar");
        c.add("Nissan Magnite");
        c.add("Skoda Octavia");
        c.add("Tata Tiago");
        c.add("Hyundai i20");
        c.add("Mahindra Scorpio");
        c.add("Maruti Celerio");
        c.add("Renault Kwid");
        c.add("Hyundai Santro");
        c.add("Maruti Ertiga");
        c.setBounds(385,150,300,85);
        panel.add(c);



        try{
            Database C = new Database();
            ResultSet resultSet = C.statement.executeQuery("select * from driver");
            while (resultSet.next()){
                c.add(resultSet.getString("Carname"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        JTable table = new JTable();
        table.setBounds(20,230,1200,440);
        table.setBackground(new Color(250,239,230));
        table.setForeground(Color.BLACK);
        panel.add(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 230, 1200, 440);
        panel.add(scrollPane);


        try{
            Database C = new Database();
            String q = "select * from driver";
            ResultSet resultSet = C.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name");
        name.setBounds(100,208,80,20);
        name.setForeground(Color.BLACK);
        name.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setForeground(Color.BLACK);
        age.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        age.setBounds(250,208,80,20);
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(400,208,100,20);
        gender.setForeground(Color.BLACK);
        gender.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(gender);

        JLabel company = new JLabel("Company");
        company.setBounds(570,208,100,20);
        company.setForeground(Color.BLACK);
        company.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(company);

        JLabel Carname = new JLabel("Car Name");
        Carname.setBounds(730,208,100,20);
        Carname.setForeground(Color.BLACK);
        Carname.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Carname);

        JLabel available = new JLabel("Available");
        available.setBounds(880,208,100,20);
        available.setForeground(Color.BLACK);
        available.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(available);

        JLabel loacation = new JLabel("Loacation");
        loacation.setBounds(1050,208,100,20);
        loacation.setForeground(Color.BLACK);
        loacation.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(loacation);

        JButton display = new JButton("Display");
        display.setBounds(360,675,158,40);
        display.setBackground(Color.BLACK);
        display.setForeground(new Color(206,176,49));
        display.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(display);
        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from driver where Carname = '"+c.getSelectedItem()+"'";
                try{
                    Database c = new Database();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });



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
        new PickUp("");
    }
}