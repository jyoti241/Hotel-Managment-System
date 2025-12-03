package hotel.mang.sys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {
    JTextField nameText, ageText, salaryText, phoneText, aadharText, emailText;
    JRadioButton radioButtonM, radioButtonF;
    JComboBox comboBox;
    JButton add,back;
    AddEmployee() {

        JPanel panel = new JPanel();
        panel.setBounds(10,100,745,620);
        panel.setBackground(new Color(243,212,183));
        panel.setLayout(null);
        add(panel);

        JLabel name = new JLabel("NAME");
        name.setBounds(35,34,150,40);
        name.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        name.setForeground(Color.black);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(250,34,300,40);
        nameText.setBackground(new Color(255,243,238));
        nameText.setFont(new Font("Baskerville Old Face", Font.BOLD, 35));
        nameText.setForeground(Color.black);
        panel.add(nameText);

        JLabel Age = new JLabel("AGE");
        Age.setBounds(35,90,150,40);
        Age.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        Age.setForeground(Color.black);
        panel.add(Age);
        ageText = new JTextField();
        ageText.setBounds(250,90,300,40);
        ageText.setBackground(new Color(255,243,238));
        ageText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        ageText.setForeground(Color.black);
        panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(35,140,180,40);
        gender.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        gender.setForeground(Color.black);
        panel.add(gender);

        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(250,140,150,40);
        radioButtonM.setBackground(new Color(255,243,238));
        radioButtonM.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        radioButtonM.setForeground(Color.black);
        panel.add(radioButtonM);

        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(430,140,190,40);
        radioButtonF.setBackground(new Color(255,243,238));
        radioButtonF.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        radioButtonF.setForeground(Color.black);
        panel.add(radioButtonF);

        JLabel job = new JLabel("JOB");
        job.setBounds(35,200,150,40);
        job.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        job.setForeground(Color.black);
        panel.add(job);

        comboBox = new JComboBox(new String[]{"Front Desk", "Housekeeping", "Kitchen Staff","Room Service", "Manager", "Accountant","Chef"});
        comboBox.setBackground(new Color(255,243,238));
        comboBox.setBounds(250,200,300,40);
        comboBox.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        comboBox.setForeground(Color.black);
        panel.add(comboBox);

        JLabel salary = new JLabel("SALARY");
        salary.setBounds(35,258,180,40);
        salary.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        salary.setForeground(Color.black);
        panel.add(salary);
        salaryText = new JTextField();
        salaryText.setBounds(250,258,300,40);
        salaryText.setBackground(new Color(255,243,238));
        salaryText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        salaryText.setForeground(Color.black);
        panel.add(salaryText);

        JLabel phone = new JLabel("PHONE");
        phone.setBounds(35,314,150,40);
        phone.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        phone.setForeground(Color.black);
        panel.add(phone);
        phoneText = new JTextField();
        phoneText.setBounds(250,314,300,40);
        phoneText.setBackground(new Color(255,243,238));
        phoneText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        phoneText.setForeground(Color.black);
        panel.add(phoneText);

        JLabel aadhar = new JLabel("AADHAR");
        aadhar.setBounds(35,370,180,40);
        aadhar.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        aadhar.setForeground(Color.black);
        panel.add(aadhar);
        aadharText = new JTextField();
        aadharText.setBounds(250,370,300,40);
        aadharText.setBackground(new Color(255,243,238));
        aadharText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        aadharText.setForeground(Color.black);
        panel.add(aadharText);

        JLabel email = new JLabel("EMAIL");
        email.setBounds(35,426,150,40);
        email.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        email.setForeground(Color.black);
        panel.add(email);
        emailText = new JTextField();
        emailText.setBounds(250,426,300,40);
        emailText.setBackground(new Color(255,243,238));
        emailText.setFont(new Font("Baskerville Old Face", Font.BOLD, 38));
        emailText.setForeground(Color.black);
        panel.add(emailText);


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


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1450, 780, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1480, 730);
        add(l3);


        setLayout(null);
        setSize(1480, 780);
        setBackground(new Color(0, 0, 0));
        setLocation(10, 25);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String Name = nameText.getText();
            String Age = ageText.getText();
            String Salary = salaryText.getText();
            String Phone = phoneText.getText();
            String Email = emailText.getText();
            String Aadhar = aadharText.getText();
            String Job = (String) comboBox.getSelectedItem();
            String Gender = null;
            if (radioButtonM.isSelected()){
                Gender = "Male";
            } else if (radioButtonF.isSelected()) {
                Gender = " Female";
            }

            try{
                Database c = new Database();
                String q = "insert into employee values('"+Name+"', '"+Age+"', '"+Gender+"', '"+Job+"', '"+Salary+"','"+Phone+"', '"+Email+"', '"+Aadhar+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Employee Added");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }


        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new AddEmployee();
    }
}


