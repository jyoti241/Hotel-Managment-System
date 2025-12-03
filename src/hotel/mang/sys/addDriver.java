package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addDriver extends JFrame implements ActionListener {
    JTextField nameText, ageText,carCText,carNText,locText;
    JComboBox comboBox, comboBox1;
    JButton add, back;
    addDriver(){

        JPanel panel = new JPanel();
        panel.setBounds(10,100,790,590);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JLabel name = new JLabel("NAME");
        name.setBounds(27,27,131,35);
        name.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        name.setForeground(Color.BLACK);
        panel.add(name);

        nameText = new JTextField();
        nameText.setBounds(349,27,381,35);
        nameText.setForeground(Color.BLACK);
        nameText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        nameText.setBackground(new Color(255,243,238));
        panel.add(nameText);

        JLabel age = new JLabel("AGE");
        age.setBounds(27,95,131,35);
        age.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        age.setForeground(Color.BLACK);
        panel.add(age);
        ageText = new JTextField();
        ageText.setBounds(349,95,381,35);
        ageText.setForeground(Color.BLACK);
        ageText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        ageText.setBackground(new Color(255,243,238));panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(27,165,174,35);
        gender.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        gender.setForeground(Color.BLACK);
        panel.add(gender);

        comboBox = new JComboBox(new String[]{"Male","Female"});
        comboBox.setBounds(349,165,381,35);
        comboBox.setForeground(Color.BLACK);
        comboBox.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        comboBox.setBackground(new Color(255,243,238));
        panel.add(comboBox);

        JLabel carC = new JLabel("CAR COMPANY");
        carC.setBounds(27,232,300,35);
        carC.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        carC.setForeground(Color.BLACK);
        panel.add(carC);
        carCText = new JTextField();
        carCText.setBounds(349,232,381,35);
        carCText.setForeground(Color.BLACK);
        carCText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        carCText.setBackground(new Color(255,243,238));
        panel.add(carCText);

        JLabel carN = new JLabel("CAR NAME");
        carN.setBounds(27,300,381,35);
        carN.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        carN.setForeground(Color.BLACK);
        panel.add(carN);
        carNText = new JTextField();
        carNText.setBounds(349,300,381,35);
        carNText.setForeground(Color.BLACK);
        carNText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        carNText.setBackground(new Color(255,243,238));
        panel.add(carNText);

        JLabel available = new JLabel("AVAILABLE");
        available.setBounds(27,368,300,35);
        available.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        available.setForeground(Color.BLACK);
        panel.add(available);
        comboBox1 = new JComboBox(new String[]{"YES","NO"});
        comboBox1.setBounds(349,368,381,35);
        comboBox1.setForeground(Color.BLACK);
        comboBox1.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        comboBox1.setBackground(new Color(255,243,238));
        panel.add(comboBox1);

        JLabel loc = new JLabel("LOCATION");
        loc.setBounds(27,436,300,35);
        loc.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        loc.setForeground(Color.BLACK);
        panel.add(loc);
        locText = new JTextField();
        locText.setBounds(349,436,381,35);
        locText.setForeground(Color.BLACK);
        locText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        locText.setBackground(new Color(255,243,238));panel.add(locText);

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



        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/adddriver.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1450, 730);
        add(l3);


        setLayout(null);
        setSize(1450,780);
        setBackground(new Color(0,0,0));
        setLocation(50,25);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String Name = nameText.getText();
            String Age = ageText.getText();
            String Gender = (String) comboBox.getSelectedItem();
            String Company = carCText.getText();
            String Carname = carNText.getText();
            String Available =(String)  comboBox1.getSelectedItem();
            String Location = locText.getText();

            try{
                Database c = new Database();
                String q = "insert into driver values('"+Name+"','"+Age+"', '"+Gender+"', '"+Company+"', '"+Carname+"','"+Available+"', '"+Location+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Driver Added");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }

        }else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new addDriver();
    }

}
