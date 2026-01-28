package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class pin2 extends JFrame {

    String pin;

    JTextField t1,t2;
    pin2(String pin){

        this.pin=pin;

        JLabel l1 = new JLabel("ENTER YOUR NEW PIN");
        l1.setBounds(430,190,400,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l1);

        JLabel l2 = new JLabel("Your New PIN");
        l2.setBounds(350,230,200,20);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Tahoma",Font.BOLD,13));
        add(l2);

        t1 = new JTextField();
        t1.setBounds(500,230,100,20);
        t1.setBackground(new Color(180,224,231));
        t1.setForeground(Color.BLACK);
        add(t1);

        JLabel l3 = new JLabel("Re-enter Your PIN");
        l3.setBounds(350,270,200,20);
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("Tahoma",Font.BOLD,13));
        add(l3);

        t2 = new JTextField();
        t2.setBounds(500,270,100,20);
        t2.setBackground(new Color(180,224,231));
        t2.setForeground(Color.BLACK);
        add(t2);

        JButton b1 = new JButton("Update");
        b1.setBounds(610,355,100,25);
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    try {
                        conn c = new conn();

                        String pin1 = t1.getText();
                        String pin2 = t2.getText();

                        if (pin1.equals("")){
                            JOptionPane.showMessageDialog(null,"Please enter your new pin");
                            return;
                        } else if (pin2.equals("")) {
                            JOptionPane.showMessageDialog(null,"Please re-enter your new pin");
                            return;

                        }

                        String q = "update deposit set pin = '"+pin1+"' where pin = '"+pin+"'";
                        String q1 = "update login set pin = '"+pin1+"' where pin = '"+pin+"'";
                        String q2 = "update signup3 set pin = '"+pin1+"' where pin = '"+pin+"'";

                        c.statement.executeUpdate(q);
                        c.statement.executeUpdate(q1);
                        c.statement.executeUpdate(q2);


                        JOptionPane.showMessageDialog(null,"Updated Successfully");
                        setVisible(false);
                        new main2(pin2);


                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            }
        });
        add(b1);

        JButton b2 = new JButton("Back");
        b2.setBounds(610,400,100,25);
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.BLACK);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b2){
                    new main2(pin);
                }

            }
        });
        add(b2);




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

        new pin2("");
    }
}
