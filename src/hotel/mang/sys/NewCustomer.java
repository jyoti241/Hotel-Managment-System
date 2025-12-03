package hotel.mang.sys;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {
    JComboBox comboBox;
    JTextField textFieldNumber ,TextName, TextCountry,TextDeposite;
    JRadioButton r1, r2;
    Choice c1;
    JLabel date;

    JButton add,back; String pin;

    NewCustomer(String pin) {
        this.pin = pin;

        JPanel panel = new JPanel();
        panel.setBounds(30,100,840,600);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/newcoustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1480, 730);
        add(l3);

        JLabel labelID = new JLabel("ID :");
        labelID.setBounds(35,20,200,35);
        labelID.setForeground(Color.black);
        labelID.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelID);

        comboBox = new JComboBox(new String[] {"Passport", "Aadhar Card", "Voter Id", "Driving License"});
        comboBox.setBounds(320,20,300,35);
        comboBox.setBackground(new Color(255,243,238));
        comboBox.setForeground(Color.black);
        comboBox.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(comboBox);

        JLabel labelNumber = new JLabel("Number :");
        labelNumber.setBounds(35,75,200,35);
        labelNumber.setForeground(Color.black);
        labelNumber.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelNumber);
        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(320,75,300,35);
        textFieldNumber.setBackground(new Color(255,243,238));
        panel.add(textFieldNumber);

        JLabel labelname = new JLabel("Name :");
        labelname.setBounds(35,130,200,35);
        labelname.setForeground(Color.black);
        labelname.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelname);
        TextName = new JTextField();
        TextName.setBounds(320,130,300,35);
        TextName.setBackground(new Color(255,243,238));
        panel.add(TextName);


        JLabel labelGender = new JLabel("Gender :");
        labelGender.setBounds(35,185,200,35);
        labelGender.setForeground(Color.black);
        labelGender.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        r1.setForeground(Color.BLACK);
        r1.setBackground(new Color(255,243,238));
        r1.setBounds(320,185,90,35);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        r2.setForeground(Color.black);
        r2.setBackground(new Color(255,243,238));
        r2.setBounds(450,185,120,35);
        panel.add(r2);

        JLabel labelCountry = new JLabel("Country :");
        labelCountry.setBounds(35,240,200,35);
        labelCountry.setForeground(Color.black);
        labelCountry.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelCountry);
        TextCountry = new JTextField();
        TextCountry.setBounds(320,240,300,35);
        TextCountry.setBackground(new Color(255,243,238));
        panel.add(TextCountry);


        JLabel labelRoom = new JLabel("Allocated Room No. :");
        labelRoom.setBounds(30,310,280,35);
        labelRoom.setForeground(Color.black);
        labelRoom.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelRoom);

        c1 = new Choice();
        try{

            Database c = new Database();
            ResultSet resultSet = c.statement.executeQuery("select * from room");
            while (resultSet.next()){
                c1.add(resultSet.getString("Roomnumber"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        c1.setBounds(320,310,300,35);
        c1.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        c1.setForeground(Color.black);
        c1.setBackground(new Color(255,243,238));
        panel.add(c1);

        JLabel labelCIS = new JLabel("Checked-In :");
        labelCIS.setBounds(35,390,200,35);
        labelCIS.setForeground(Color.black);
        labelCIS.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelCIS);

        Date date1 = new Date();

        date = new JLabel(""+date1);
        date.setBounds(320,390,380,35);
        date.setForeground(Color.black);
        date.setBackground(new Color(255,243,238));
        date.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(date);


        JLabel labelDeposite = new JLabel("Deposite :");
        labelDeposite.setBounds(35,450,200,35);
        labelDeposite.setForeground(Color.black);
        labelDeposite.setFont(new Font("Baskerville Old Face", Font.BOLD, 28));
        panel.add(labelDeposite);
        TextDeposite = new JTextField();
        TextDeposite.setBounds(320,450,300,35);
        TextDeposite.setBackground(new Color(255,243,238));
        panel.add(TextDeposite);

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


        setLayout(null);
        setSize(1480, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(10, 25);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            Database c = new Database();
            String radioBTn = null;
            if (r1.isSelected()){
                radioBTn = "Male";
            } else if (r2.isSelected()) {
                radioBTn = "Female";
            }

            String s1 = (String)comboBox.getSelectedItem();
            String s2 =  textFieldNumber.getText();
            String s3 =  TextName.getText();
            String s4 =  radioBTn;
            String s5 =  TextCountry.getText();
            String s6 =  c1.getSelectedItem();
            String s7 =  date.getText();
            String s8 = TextDeposite.getText();

            try {

                String q ="insert into customer values ('"+s1+"', '"+s2+"','"+s3+"','"+s4+"', '"+s5+"', '"+s6+"', '"+s7+"', '"+s8+"')";
                String q1 = "update room set availability = 'Occupied' where Roomnumber = "+s6;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null, "added Successfully");
                setVisible(false);

            }catch (Exception E) {
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }


    }

    public static void main(String[] args) {
        new NewCustomer("");
    }
}
