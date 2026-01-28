package Bank.Management.System;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

public class Signup extends JFrame {
    Random ran = new Random();
    long first4 = (ran.nextLong(9000)+1000);
    String first = " " +first4;

    JTextField t1,t2,t3,t4,t5,t6,t7;

    JDateChooser d1;

    JRadioButton r1,r2,r3,r4;

    Signup(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,90,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(i2);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(20,20,100,90);
        add(label);

        JLabel l1 = new JLabel("APPLICATION FORM NO." +first);
        l1.setBounds(200,0,500,100);
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("Tahoma",Font.BOLD,25));
        add(l1);

        JLabel l2 = new JLabel("Page 1");
        l2.setBounds(350,80,100,30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l2);

        JLabel l3 = new JLabel("Personal Details");
        l3.setBounds(330,110,150,30);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l3);

        JLabel l4 = new JLabel("Name:");
        l4.setBounds(100,150,150,30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l4);

        t1 = new JTextField();
        t1.setBounds(300,155,250,20);
        t1.setForeground(Color.BLACK);
        t1.setBackground(Color.WHITE);
        add(t1);


        JLabel l5 = new JLabel("Father's Name:");
        l5.setBounds(100,200,150,30);
        l5.setForeground(Color.BLACK);
        l5.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l5);

        t2 = new JTextField();
        t2.setBounds(300,205,250,20);
        t2.setForeground(Color.BLACK);
        t2.setBackground(Color.WHITE);
        add(t2);

        JLabel l6 = new JLabel("Gender:");
        l6.setBounds(100,250,150,30);
        l6.setForeground(Color.BLACK);
        l6.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l6);

        r1 = new JRadioButton("Male");
        r1.setBounds(300,255,100,20);
        r1.setForeground(Color.BLACK);
        r1.setBackground(new Color(222,255,228));
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(400,255,100,20);
        r2.setForeground(Color.BLACK);
        r2.setBackground(new Color(222,255,228));
        add(r2);

        JLabel l7 = new JLabel("Date of Birth:");
        l7.setBounds(100,300,150,30);
        l7.setForeground(Color.BLACK);
        l7.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l7);

        d1 = new JDateChooser();
        d1.setBounds(300,305,250,20);
        d1.setBackground(Color.WHITE);
        d1.setForeground(Color.BLACK);
        add(d1);

        JLabel l8 = new JLabel("Email address:");
        l8.setBounds(100,350,150,30);
        l8.setForeground(Color.BLACK);
        l8.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l8);

        t3 = new JTextField();
        t3.setBounds(300,355,250,20);
        t3.setForeground(Color.BLACK);
        t3.setBackground(Color.WHITE);
        add(t3);

        JLabel l9 = new JLabel("Martial Status:");
        l9.setBounds(100,400,150,30);
        l9.setForeground(Color.BLACK);
        l9.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l9);

        r3 = new JRadioButton("Married");
        r3.setBounds(300,405,100,20);
        r3.setForeground(Color.BLACK);
        r3.setBackground(new Color(222,255,228));
        add(r3);

        r4 = new JRadioButton("Unmarried");
        r4.setBounds(400,405,100,20);
        r4.setForeground(Color.BLACK);
        r4.setBackground(new Color(222,255,228));
        add(r4);

        JLabel l10 = new JLabel("Address:");
        l10.setBounds(100,450,150,30);
        l10.setForeground(Color.BLACK);
        l10.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l10);

        t4 = new JTextField();
        t4.setBounds(300,455,250,20);
        t4.setForeground(Color.BLACK);
        t4.setBackground(Color.WHITE);
        add(t4);

        JLabel l11 = new JLabel("City:");
        l11.setBounds(100,500,150,30);
        l11.setForeground(Color.BLACK);
        l11.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l11);

        t5 = new JTextField();
        t5.setBounds(300,505,250,20);
        t5.setForeground(Color.BLACK);
        t5.setBackground(Color.WHITE);
        add(t5);

        JLabel l12 = new JLabel("Pin Code:");
        l12.setBounds(100,550,150,30);
        l12.setForeground(Color.BLACK);
        l12.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l12);

        t6 = new JTextField();
        t6.setBounds(300,555,250,20);
        t6.setForeground(Color.BLACK);
        t6.setBackground(Color.WHITE);
        add(t6);

        JLabel l13 = new JLabel("State:");
        l13.setBounds(100,600,150,30);
        l13.setForeground(Color.BLACK);
        l13.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l13);

        t7 = new JTextField();
        t7.setBounds(300,605,250,20);
        t7.setForeground(Color.BLACK);
        t7.setBackground(Color.WHITE);
        add(t7);

        JButton b1 = new JButton("Next");
        b1.setBounds(700,605,100,20);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.white);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    conn c = new conn();
                    String formno = first;
                    String name = t1.getText();
                    String fname = t2.getText();
                    String gender = null;
                    if (r1.isSelected()){
                        gender = "male";
                    } else if (r2.isSelected()){
                        gender = "female";
                    }
                    String dob = ((JTextField) d1.getDateEditor().getUiComponent()).getText();
                    String email = t3.getText();
                    String mstatus = null;
                    if (r3.isSelected()){
                        mstatus = "married";
                    } else if (r4.isSelected()) {
                        mstatus = "unmarried";

                    }
                    String address = t4.getText();
                    String city = t5.getText();
                    String pin_code = t6.getText();
                    String state = t7.getText();

                    String q = "insert into signup values ('"+formno+"','"+name+"','"+fname+"','"+gender+"','"+dob+"','"+email+"','"+mstatus+"','"+address+"','"+city+"','"+pin_code+"','"+state+"')";
                    c.statement.executeUpdate(q);
                    new Signup2();
                    setVisible(false);



                } catch (Exception E) {
                    E.printStackTrace();
                }

            }
        });
        add(b1);

        setSize(850,750);
        getContentPane().setBackground(new Color(222,255,228));
        setLocation(250,0);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Signup();

    }
}
