package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {
    JLabel label1, label2;
    JTextField textField1;
    JPasswordField passwordField1;
    JButton button1, button2;

    login(){
        super("Hotel Management System");

        label1 = new JLabel("User Name ");
        label1.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        label1.setForeground(new Color(206,176,49));
        label1.setBounds(107,467,200,57);
        add(label1);

        textField1 = new JTextField(15);
        textField1.setBounds(318,468,348,45);
        textField1.setFont(new Font("Algerian", Font.BOLD, 30));
        add(textField1);

        label2 = new JLabel("Password ");
        label2.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        label2.setForeground(new Color(206,176,49));
        label2.setBounds(107, 572, 233, 57);
        add(label2);

        passwordField1 = new JPasswordField(15);
        passwordField1.setBounds(318, 572, 348, 45);
        passwordField1.setFont(new Font("Algerian", Font.BOLD, 30));
        add(passwordField1);

        button1 = new JButton("LOG IN");
        button1.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        button1.setForeground(new Color(206,176,49));
        button1.setBackground(Color.BLACK);
        button1.setBounds(195,667,167,69);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CANCEL");
        button2.setFont(new Font("Baskerville Old Face", Font.BOLD, 30));
        button2.setForeground(new Color(206,176,49));
        button2.setBackground(Color.BLACK);
        button2.setBounds(398,667,167,69);
        button2.addActionListener(this);
        add(button2);



        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icon/logg.gif") );
        Image i2 = i1.getImage().getScaledInstance(780, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);


        setLocation(250,10);
        setSize(800,800);
        setVisible(true);
        setLayout(null);
        getContentPane().setBackground(new Color(0,0,0));

    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == button1){
            try{
                Database connection = new Database();
                String user = textField1.getText();
                String pass = passwordField1.getText();

                String querry = "select * from login where username= '"+user+"' and password='"+pass+"' ";
                ResultSet resultSet = connection.statement.executeQuery(querry);

                if(((ResultSet) resultSet).next()){
                    new Dashboard();
                    setVisible(false);

                }else {
                    JOptionPane.showMessageDialog(null,"Invalid Password");
                }

            }catch (Exception E){
                E.printStackTrace();
            }


        }else {
            System.exit(102);
        }

    }

    public static void main(String[]args){
        new login();
    }
}


