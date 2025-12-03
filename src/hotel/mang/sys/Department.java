package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {
    String pin;
    Department(String pin) {
        this.pin=pin;
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1280, 750);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBackground(new Color(250, 239, 230));
        table.setForeground(Color.BLACK);
        table.setBounds(50,140,700,350);
        table.setRowHeight(50);
        panel.add(table);

        Font font = new Font("Baskerville Old Faceial", Font.PLAIN, 24);
        table.setFont(font);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 140, 700, 350);
        panel.add(scrollPane);

        try{
            Database c = new Database();
            String departmentInfo = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(departmentInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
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

        JLabel label1 = new JLabel("Department");
        label1.setBounds(130,80,180,40);
        label1.setForeground(Color.BLACK);
        label1.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(label1);

        JLabel label2 = new JLabel("Budget");
        label2.setBounds(431,80,105,40);
        label2.setForeground(Color.BLACK);
        label2.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(label2);

        setLayout(null);
        setSize(1280,755 );
        setBackground(new Color(0, 0, 0));
        setLocation(120, 50);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Department("");
    }
}
