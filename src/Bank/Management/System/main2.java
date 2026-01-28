package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main2 extends JFrame {
    String pin;
    main2(String pin){

        this.pin =pin;

        JLabel l1 = new JLabel("Please Select Your Transaction");
        l1.setBounds(380,200,400,20);
        l1.setForeground(Color.white);
        l1.setFont(new Font("Tahoma",Font.BOLD,19));
        add(l1);

        JButton b1 = new JButton("DEPOSIT");
        b1.setBounds(340,263,120,30);
        b1.setBackground(new Color(0,103,79));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    new Deposit(pin);
                }

            }
        });
        add(b1);

        JButton b2 = new JButton("FAST CASH");
        b2.setBounds(340,306,120,30);
        b2.setBackground(new Color(0,103,79));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b2){
                    new Fastcash(pin);
                    setVisible(false);
                }

            }
        });
        add(b2);

        JButton b3 = new JButton("PIN CHANGE");
        b3.setBounds(340,350,120,30);
        b3.setBackground(new Color(0,103,79));
        b3.setForeground(Color.WHITE);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b3){
                    new pin2(pin);
                    setVisible(false);
                }

            }
        });
        add(b3);

        JButton b4 = new JButton("CASH WITHDRAWL");
        b4.setBounds(555,263,160,30);
        b4.setBackground(new Color(0,103,79));
        b4.setForeground(Color.WHITE);
        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b4){
                    new Withdrawl(pin);
                    setVisible(false);
                }

            }
        });
        add(b4);

        JButton b5 = new JButton("MINI STATEMENT");
        b5.setBounds(555,306,160,30);
        b5.setBackground(new Color(0,103,79));
        b5.setForeground(Color.WHITE);
        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (e.getSource()==b5){
                    new ministaement(pin);
                }

            }
        });
        add(b5);

        JButton b6 = new JButton("BALANCE ENQUIRY");
        b6.setBounds(555,350,160,30);
        b6.setBackground(new Color(0,103,79));
        b6.setForeground(Color.WHITE);
        b6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b6){
                    new Balance(pin);
                    setVisible(false);
                }

            }
        });
        add(b6);

        JButton b7 = new JButton("EXIT");
        b7.setBounds(555,395,160,30);
        b7.setBackground(new Color(0,103,79));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b7){
                    System.exit(102);
                }

            }
        });
        add(b7);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1300,800,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(i2);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0,0,1300,800);
        add(label);

        setSize(1300,800);
        setLayout(null);
        setVisible(true);

    }

    static void main(String[] args) {
        new main2("");
    }
}
