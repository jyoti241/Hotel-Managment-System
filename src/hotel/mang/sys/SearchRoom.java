package hotel.mang.sys;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame implements ActionListener{
    String pin;
    JCheckBox checkBox;
    Choice choice;
    JTable table;
    JButton add, back;
    SearchRoom(String pin) {
        this.pin=pin;
        JPanel panel = new JPanel();
        panel.setBounds(40,105,860,600);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/searchroom.gif"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1480, 730);
        add(l3);

        JLabel rbt = new JLabel("Room Bed Type:");
        rbt.setBounds(15,40,200,20);
        rbt.setForeground(Color.black);
        rbt.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(rbt);

        JLabel rn = new JLabel("Room Number");
        rn.setBounds(22,162,150,20);
        rn.setForeground(Color.black);
        rn.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(rn);

        JLabel available = new JLabel("Availability");
        available.setBounds(185,162,150,20);
        available.setForeground(Color.black);
        available.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(available);

        JLabel price = new JLabel("Price");
        price.setBounds(550,162,150,20);
        price.setForeground(Color.black);
        price.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(price);

        JLabel BT = new JLabel("Bed Type");
        BT.setBounds(700,162,150,20);
        BT.setForeground(Color.black);
        BT.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(BT);

        JLabel SS = new JLabel("Clean Status");
        SS.setBounds(380,162,150,20);
        SS.setForeground(Color.black);
        SS.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(SS);



        checkBox = new JCheckBox("Only Display Available");
        checkBox.setBounds(400,40,220,25);
        checkBox.setForeground(Color.black);
        checkBox.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
        panel.add(checkBox);

        choice = new Choice();
        choice.add("King");
        choice.add("Queen");
        choice.add("Twin");
        choice.setBounds(250,40,120,20);
        panel.add(choice);

        table = new JTable();
        table.setBounds(0,187,850,300);
        table.setForeground(Color.black);
        table.setBackground(new Color(250,239,230));
        panel.add(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 187, 850, 300);
        panel.add(scrollPane);

        try{
            Database c = new Database();
            String q = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        add = new JButton("Search");
        add.setBounds(200,500,120,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("Back");
        back.setBounds(380,500,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);


        setLayout(null);
        setSize(1480, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(10, 25);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add) {
            String Q = "select * from Room where bed_type = '" + choice.getSelectedItem() + "'";
            String Q1 = "select * from Room where availability = 'Available'  And bed_type = '" + choice.getSelectedItem() + "'";
            try {
                Database c = new Database();
                ResultSet resultSet = c.statement.executeQuery(Q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

                if (checkBox.isSelected()) {
                    ResultSet resultSet1 = c.statement.executeQuery(Q1);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet1));
                }
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else {
            setVisible(false);
        }

    }
    public static void main(String[] args) {
        new SearchRoom("");
    }


}
