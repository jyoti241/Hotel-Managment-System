package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame {
    String pin;

    UpdateCheck(String pin) {
        this.pin = pin;

        JPanel panel = new JPanel();
        panel.setBounds(20,100,800,600);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/cin.png"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1480, 730);
        add(l3);

        JLabel label2  = new JLabel("ID :");
        label2.setBounds(25,28,80,35);
        label2.setForeground(Color.BLACK);
        label2.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label2);

        Choice c = new Choice();
        c.setBounds(300,28,312,45);
        c.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        c.setBackground(new Color(255,243,238));
        panel.add(c);

        try {
            Database C = new Database();
            ResultSet resultSet = C.statement.executeQuery("select * from customer");
            while (resultSet.next()){
                c.add(resultSet.getString("number"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label3  = new JLabel("Room Number :");
        label3.setBounds(25,116,290,35);
        label3.setForeground(Color.BLACK);
        label3.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label3);

        JTextField textField3 = new JTextField();
        textField3.setBounds(300,116,312,45);
        textField3.setBackground(new Color(255,243,238));
        textField3.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(textField3);

        JLabel label4  = new JLabel("Name :");
        label4.setBounds(25,195,290,35);
        label4.setForeground(Color.BLACK);
        label4.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label4);

        JTextField textField4 = new JTextField();
        textField4.setBounds(300,195,312,45);
        textField4.setBackground(new Color(255,243,238));
        textField4.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(textField4);

        JLabel label5  = new JLabel("Checked-in :");
        label5.setBounds(25,275,290,35);
        label5.setForeground(Color.BLACK);
        label5.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label5);

        JTextField textField5 = new JTextField();
        textField5.setBounds(300,275,312,45);
        textField5.setBackground(new Color(255,243,238));
        textField5.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(textField5);

        JLabel label6  = new JLabel("Amount Paid (Rs):");
        label6.setBounds(20,352,290,35);
        label6.setForeground(Color.BLACK);
        label6.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label6);

        JTextField textField6 = new JTextField();
        textField6.setBounds(300,352,312,45);
        textField6.setBackground(new Color(255,243,238));
        textField6.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(textField6);

        JLabel label7  = new JLabel("Pending Amount:");
        label7.setBounds(25,420,290,35);
        label7.setForeground(Color.BLACK);
        label7.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        panel.add(label7);

        JTextField textField7 = new JTextField();
        textField7.setBackground(new Color(255,243,238));
        textField7.setFont( new Font("Baskerville Old Face", Font.BOLD,35));
        textField7.setBounds(300,420,312,45);
        panel.add(textField7);


        JButton update = new JButton("Update");
        update.setBounds(158,519,140,42);
        update.setForeground(new Color(206,176,49));
        update.setBackground(Color.BLACK);
        update.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Database C  = new Database();
                    String q = c.getSelectedItem();
                    String room = textField3.getText();
                    String name = textField4.getText();
                    String check = textField5.getText();
                    String amount = textField6.getText();
                    C.statement.executeUpdate("update customer  set Room = '"+room+"', Name = '"+name+"', Checktime = '"+check+"', Deposite = '"+amount+"' where Number = '"+q+"'");
                    JOptionPane.showMessageDialog(null, "Updated Successfully");
                    setVisible(false);

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });



        JButton back = new JButton("Back");
        back.setBounds(350,519,121,42);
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

        JButton check = new JButton("Check");
        check.setBounds(517,519,126,42);
        check.setForeground(new Color(206,176,49));
        check.setBackground(Color.BLACK);
        check.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = c.getSelectedItem();
                String q = "select * from customer where number = '"+id+"'";
                try{
                    Database c = new Database();
                    ResultSet resultSet = c.statement.executeQuery(q);

                    while (resultSet.next()){
                        textField3.setText(resultSet.getString("Room"));
                        textField4.setText(resultSet.getString("Name"));
                        textField5.setText(resultSet.getString("Checktime"));
                        textField6.setText(resultSet.getString("Deposite"));
                    }

                    ResultSet resultSet1 = c.statement.executeQuery("select * from room where Roomnumber =  '"+textField3.getText()+"'");

                    while (resultSet1.next()){
                        String price = resultSet1.getString("Price");
                        int amountPaid = Integer.parseInt(price) - Integer.parseInt(textField6.getText());
                        textField7.setText(""+amountPaid);
                    }
                }catch (Exception E ){
                    E.printStackTrace();
                }
            }
        });



        setLayout(null);
        setSize(1480, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(10, 25);
        setVisible(true);
    }
    public static void main(String[] args) {
        new UpdateCheck("");
    }


}
