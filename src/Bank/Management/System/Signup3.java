package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame {

    JRadioButton r1,r2,r3,r4,r5,r6,r7,r8,r9,r10;
    Signup3(){

        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i.getImage().getScaledInstance(90,80,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(i2);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(20,20,90,80);
        add(label);

        JLabel l1 = new JLabel("Page 3 :-");
        l1.setBounds(200,20,150,50);
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("Tahoma",Font.BOLD,16));
        add(l1);

        JLabel l2 = new JLabel("Account Details");
        l2.setBounds(200,50,150,50);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Tahoma",Font.BOLD,16));
        add(l2);

        JLabel l3 = new JLabel("Account Type:");
        l3.setBounds(70,100,150,50);
        l3.setBackground(new Color(180,224,231));
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l3);

        r1 = new JRadioButton("Saving Account");
        r1.setBackground(new Color(180,224,231));
        r1.setForeground(Color.BLACK);
        r1.setBounds(70,150,150,20);
        add(r1);

        r2 = new JRadioButton("Current Account");
        r2.setBackground(new Color(180,224,231));
        r2.setForeground(Color.BLACK);
        r2.setBounds(70,180,150,20);
        add(r2);

        r3 = new JRadioButton("Fixed Deposit Account");
        r3.setBackground(new Color(180,224,231));
        r3.setForeground(Color.BLACK);
        r3.setBounds(250,150,180,20);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setBackground(new Color(180,224,231));
        r4.setForeground(Color.BLACK);
        r4.setBounds(250,180,200,20);
        add(r4);

        JLabel l4 = new JLabel("Card Number:");
        l4.setBounds(70,250,150,50);
        l4.setBackground(new Color(180,224,231));
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l4);

        JLabel l5 = new JLabel("(Your 16-digit Card Number)");
        l5.setBounds(70,275,200,50);
        l5.setBackground(new Color(180,224,231));
        l5.setForeground(Color.BLACK);
        l5.setFont(new Font("Tahoma",Font.BOLD,10));
        add(l5);

        JLabel l7 = new JLabel("XXXX-XXXX-XXXX-4274");
        l7.setBounds(300,250,200,50);
        l7.setBackground(new Color(180,224,231));
        l7.setForeground(Color.BLACK);
        l7.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l7);

        JLabel l8 = new JLabel("PIN:");
        l8.setBounds(70,350,150,50);
        l8.setBackground(new Color(180,224,231));
        l8.setForeground(Color.BLACK);
        l8.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l8);

        JLabel l9 = new JLabel("(4-digit-password)");
        l9.setBounds(70,370,150,50);
        l9.setBackground(new Color(180,224,231));
        l9.setForeground(Color.BLACK);
        l9.setFont(new Font("Tahoma",Font.BOLD,10));
        add(l9);

        JLabel l10 = new JLabel("XXXX");
        l10.setBounds(300,350,150,50);
        l10.setBackground(new Color(180,224,231));
        l10.setForeground(Color.BLACK);
        l10.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l10);

        JLabel l11 = new JLabel("Services Required:");
        l11.setBounds(70,430,150,50);
        l11.setBackground(new Color(180,224,231));
        l11.setForeground(Color.BLACK);
        l11.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l11);

        r5 = new JRadioButton("ATM CARD");
        r5.setBackground(new Color(180,224,231));
        r5.setForeground(Color.BLACK);
        r5.setBounds(70,480,150,20);
        add(r5);

        r6 = new JRadioButton("Mobile Banking");
        r6.setBackground(new Color(180,224,231));
        r6.setForeground(Color.BLACK);
        r6.setBounds(70,520,150,20);
        add(r6);

        r7 = new JRadioButton("Cheque Book");
        r7.setBackground(new Color(180,224,231));
        r7.setForeground(Color.BLACK);
        r7.setBounds(70,560,150,20);
        add(r7);

        r8 = new JRadioButton("Internet Banking");
        r8.setBackground(new Color(180,224,231));
        r8.setForeground(Color.BLACK);
        r8.setBounds(300,480,150,20);
        add(r8);

        r9 = new JRadioButton("EMAIL Alerts");
        r9.setBackground(new Color(180,224,231));
        r9.setForeground(Color.BLACK);
        r9.setBounds(300,520,150,20);
        add(r9);

        r10 = new JRadioButton("E-Statement");
        r10.setBackground(new Color(180,224,231));
        r10.setForeground(Color.BLACK);
        r10.setBounds(300,560,150,20);
        add(r10);

        JButton b1 = new JButton("Submit");
        b1.setBounds(550,600,100,20);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.white);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1) {
                    String pin = null;
                    try {

                        conn c = new conn();
                        String atype = null;
                        if (r1.isSelected()) {
                            atype = "Saving Account";
                        } else if (r2.isSelected()) {
                            atype = "Current Account";

                        } else if (r3.isSelected()) {
                            atype = "Fixed Deposit Account";
                        } else if (r4.isSelected()) {
                            atype = "Recurring Deposit Account";

                        }

                        Random ran = new Random();
                        long first4 = (ran.nextLong(9000000000L) + 1409963800000000L);
                        String cardno = "" + first4;

                        Random ran1 = new Random();
                        long first5 = (ran1.nextLong(9000L) + 1000L);
                        pin = "" + first5;

                        String service_req = null;
                        if (r5.isSelected()) {
                            service_req = "ATM CARD";
                        } else if (r6.isSelected()) {
                            service_req = "Mobile Banking";
                        } else if (r7.isSelected()) {
                            service_req = "Cheque Book";
                        } else if (r8.isSelected()) {
                            service_req = "Internet Banking";
                        } else if (r9.isSelected()) {
                            service_req = "EMAIL Alerts";
                        } else if (r10.isSelected()) {
                            service_req = "E-Statement";

                        }

                        String q = "insert into signup3 values('" + atype + "','" + cardno + "','" + pin + "','" + service_req + "')";
                        String q1 = "insert into login values('" + cardno + "','" + pin + "')";
                        c.statement.executeUpdate(q);
                        c.statement.executeUpdate(q1);
                        JOptionPane.showMessageDialog(null, "Card No :" + cardno + "\n PIN :" + pin);


                    } catch (Exception E) {
                        E.printStackTrace();
                    }
                    new Deposit(pin);
                    setVisible(false);
                }

            }
        });
        add(b1);

        JButton b2 = new JButton("Cancel");
        b2.setBounds(700,600,100,20);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.white);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b2){
                    System.exit(102);
                }

            }
        });
        add(b2);


        setSize(850,750);
        getContentPane().setBackground(new Color(180,224,231));
        setLocation(250,0);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Signup3();
    }
}
