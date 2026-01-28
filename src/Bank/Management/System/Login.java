package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame {
    JTextField t1;
    JPasswordField t2;
    Login(){

        JLabel l1 = new JLabel("WELCOME TO ATM");
        l1.setBounds(300,100,300,50);
        l1.setFont(new Font("Tahoma",Font.BOLD,25));
        l1.setBackground(Color.WHITE);
        l1.setForeground(Color.white);
        add(l1);

        JLabel l2 = new JLabel("Card No :");
        l2.setBounds(200,150,100,50);
        l2.setFont(new Font("Tahoma",Font.BOLD,17));
        l2.setBackground(Color.WHITE);
        l2.setForeground(Color.white);
        add(l2);

        t1 = new JTextField();
        t1.setBounds(350,165,150,20);
        t1.setBackground(Color.WHITE);
        t1.setForeground(Color.black);
        add(t1);

        JLabel l3 = new JLabel("PIN :");
        l3.setBounds(200,200,300,50);
        l3.setFont(new Font("Tahoma",Font.BOLD,17));
        l3.setBackground(Color.WHITE);
        l3.setForeground(Color.white);
        add(l3);

        t2 = new JPasswordField();
        t2.setBounds(350,215,150,20);
        t2.setBackground(Color.WHITE);
        t2.setForeground(Color.black);
        add(t2);

        JButton b1 = new JButton("SIGN IN");
        b1.setBounds(330,250,80,20);
        b1.setForeground(Color.white);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (e.getSource()==b1){
                    try {
                        conn c = new conn();
                        String cardno = t1.getText();
                        String pin = t2.getText();
                        String q = "select * from login where card_number = '" + cardno + "'and pin = '" + pin + "'";
                        ResultSet resultSet = c.statement.executeQuery(q);
                        if (resultSet.next()){
                            new main2(pin);
                            setVisible(false);
                        }
                    } catch (Exception E) {
                        E.printStackTrace();
                    }

                }

            }
        });
        add(b1);

        JButton b2 = new JButton("CLEAR");
        b2.setBounds(450,250,80,20);
        b2.setForeground(Color.white);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b2){
                    t1.setText("");
                    t2.setText("");
                }

            }
        });
        add(b2);

        JButton b3 = new JButton("SIGN UP");
        b3.setBounds(350,280,150,20);
        b3.setForeground(Color.white);
        b3.setBackground(Color.BLACK);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (e.getSource()==b3){
                    new Signup();
                    setVisible(false);
                }

            }
        });
        add(b3);

        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i6 = i5.getImage().getScaledInstance(100,90,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i6);

        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(350,10,100,90);
        add(label1);

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image i8 = i7.getImage().getScaledInstance(100,90,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(i8);
        JLabel label3 = new JLabel(imageIcon2);
        label3.setBounds(700,300,100,90);
        add(label3);



        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image i2 = i.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(i2);

        JLabel label = new JLabel(imageIcon);
        label.setBounds(0,0,850,480);
        add(label);

        setSize(850,480);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);


    }

    public static void main(String[] args) {
        new Login();

    }
}
