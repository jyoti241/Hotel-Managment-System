package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee extends JFrame {
    String pin;
    JCheckBox checkBox;
    Choice choice;
    Employee(String pin) {
        this.pin=pin;

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1280, 750);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,80,1250,500);
        table.setBackground(new Color(250,239,230));
        table.setForeground(Color.black);
        panel.add(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 80, 1250, 500);
        panel.add(scrollPane);

        try{
            Database c = new Database();
            String EmployeeSQL = "select * from employee";
            ResultSet resultSet = c.statement.executeQuery(EmployeeSQL);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }
        JButton back = new JButton("Back");
        back.setBounds(560,600,158,40);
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

        JLabel name = new JLabel("Name");
        name.setBounds(31,40,100,20);
        name.setForeground(Color.BLACK);
        name.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(name);

        JLabel Age = new JLabel("Age");
        Age.setBounds(190,40,100,20);
        Age.setForeground(Color.BLACK);
        Age.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(Age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(350,40,100,20);
        gender.setForeground(Color.BLACK);
        gender.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(gender);


        JLabel job = new JLabel("Job");
        job.setBounds(500,40,100,20);
        job.setForeground(Color.BLACK);
        job.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(job);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(660,40,100,20);
        salary.setForeground(Color.BLACK);
        salary.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(salary);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(810,40,100,20);
        phone.setForeground(Color.BLACK);
        phone.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(phone);

        JLabel gmail = new JLabel("Gmail");
        gmail.setBounds(990,40,100,20);
        gmail.setForeground(Color.BLACK);
        gmail.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(gmail);

        JLabel aadhar = new JLabel("Aadhar");
        aadhar.setBounds(1110,40,100,20);
        aadhar.setForeground(Color.BLACK);
        aadhar.setFont( new Font("Baskerville Old Face", Font.BOLD,20));
        panel.add(aadhar);

        setLayout(null);
        setSize(1280,750 );
        setBackground(new Color(0, 0, 0));
        setLocation(120, 50);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Employee("");
    }
}
