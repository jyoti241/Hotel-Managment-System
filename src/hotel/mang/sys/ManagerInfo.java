package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame {
    String pin;
    ManagerInfo(String pin) {
        this.pin=pin;
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1280, 750);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setForeground(Color.BLACK);
        table.setBackground(new Color(250,239,230));
        table.setBounds(10,50,1240,550);
        table.setRowHeight(50);
        panel.add(table);

        Font font = new Font("Baskerville Old Faceial", Font.PLAIN, 20);
        table.setFont(font);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 1240, 550);
        panel.add(scrollPane);
        try {
            Database c = new Database();
            String q = "select * from Employee where Job = 'Manager'";
            ResultSet resultSet = c.statement.executeQuery(q);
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
        JLabel name = new JLabel("Name");
        name.setBounds(35,20,150,25);
        name.setForeground(Color.black);
        name.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(name);

        JLabel Age = new JLabel("Age");
        Age.setBounds(190,20,150,25);
        Age.setForeground(Color.black);
        Age.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(Age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(350,20,150,25);
        gender.setForeground(Color.black);
        gender.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(gender);

        JLabel job = new JLabel("Job");
        job.setBounds(500,20,150,25);
        job.setForeground(Color.black);
        job.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(job);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(650,20,150,25);
        salary.setForeground(Color.black);
        salary.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(salary);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(800,20,150,25);
        phone.setForeground(Color.black);
        phone.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(phone);

        JLabel gmail = new JLabel("Gmail");
        gmail.setBounds(950,20,150,25);
        gmail.setForeground(Color.black);
        gmail.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(gmail);

        JLabel aadhar = new JLabel("Aadhar");
        aadhar.setBounds(1100,20,150,25);
        aadhar.setForeground(Color.BLACK);
        aadhar.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(aadhar);

        setLayout(null);
        setSize(1280,755 );
        setBackground(new Color(0, 0, 0));
        setLocation(120, 50);
        setVisible(true);

    }
    public static void main(String[] args) {
        new ManagerInfo("");
    }
}
