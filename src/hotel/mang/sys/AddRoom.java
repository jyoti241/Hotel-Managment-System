package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {
    JTextField t2,t4;
    JComboBox t3,t5,t6;
    JButton add,back;
    AddRoom() {
        JPanel panel = new JPanel();
        panel.setBounds(30,100,810,620);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);


        JLabel l2 = new JLabel("Room Number");
        l2.setBounds(21,59,345,45);
        l2.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        l2.setForeground(Color.black);
        panel.add(l2);
        t2 = new JTextField();
        t2.setBounds(387,59,380,45);
        t2.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        t2.setForeground(Color.black);
        t2.setBackground(new Color(255,243,238));
        panel.add(t2);

        JLabel l3 = new JLabel("Availability");
        l3.setBounds(21,124,345,45);
        l3.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        l3.setForeground(Color.black);
        panel.add(l3);

        t3 = new JComboBox(new String[]{"Available", "Not Available"});
        t3.setBounds(387,124,380,45);
        t3.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        t3.setForeground(Color.black);
        t3.setBackground(new Color(255,243,238));panel.add(t3);

        JLabel l4 = new JLabel("Price");
        l4.setBounds(21,213,345,45);
        l4.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        l4.setForeground(Color.black);
        panel.add(l4);

        t4 = new JTextField();
        t4.setBounds(387,213,380,45);
        t4.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        t4.setForeground(Color.black);
        t4.setBackground(new Color(255,243,238));panel.add(t4);

        JLabel l5 = new JLabel("Cleaning Status");
        l5.setBounds(21,293,345,45);
        l5.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        l5.setForeground(Color.black);
        panel.add(l5);

        t5 = new JComboBox(new String[]{"Cleaned", "Dirty"});
        t5.setBounds(387,293,380,45);
        t5.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        t5.setForeground(Color.black);
        t5.setBackground(new Color(255,243,238));panel.add(t5);

        JLabel l6 = new JLabel("Bed Type");
        l6.setBounds(21,372,345,45);
        l6.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        l6.setForeground(Color.black);
        panel.add(l6);

        t6 = new JComboBox(new String[]{"King ", "Queen","Twin"});
        t6.setBounds(387,372,380,45);
        t6.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        t6.setForeground(Color.black);
        t6.setBackground(new Color(255,243,238));panel.add(t6);

        add = new JButton("ADD");
        add.setBounds(203,517,119,56);
        add.setForeground(new Color(206,176,49));
        add.setBackground(Color.BLACK);
        add.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(376,517,148,56);
        back.setForeground(new Color(206,176,49));
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        back.addActionListener(this);
        panel.add(back);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/addroom.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1480, 730);
        add(l1);

        setLayout(null);
        setSize(1480, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(10, 25);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add){
            try{
                Database c = new Database();
                String room = t2.getText();
                String ava = (String) t3.getSelectedItem();
                String status = (String)  t5.getSelectedItem();
                String price = t4.getText();
                String type =  (String) t6.getSelectedItem();

                String q = "insert into room values('"+room+"', '"+ava+"', '"+status+"', '"+price+"', '"+type+"')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Room Successfully Added");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new AddRoom();
    }

}

