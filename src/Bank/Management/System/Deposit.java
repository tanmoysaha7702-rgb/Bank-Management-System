package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Deposit extends JFrame {
    String pin;

    JTextField t1;
    Deposit(String pin){

        this.pin = pin;

        JLabel l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setBounds(380,180,400,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l1);

        t1 = new JTextField();
        t1.setBounds(400,220,250,20);
        t1.setBackground(new Color(180,224,231));
        t1.setForeground(Color.BLACK);
        add(t1);

        JButton b1 = new JButton("Deposit");
        b1.setBackground(Color.WHITE);
        b1.setForeground(Color.BLACK);
        b1.setBounds(610,355,100,25);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    try {
                        conn c = new conn();
                        String amount = t1.getText();
                        String q = "insert into deposit values('Deposit','"+pin+"','" + amount + "')";
                        c.statement.executeUpdate(q);
                        JOptionPane.showMessageDialog(null,"Deposit. "+amount+" Successsfully");
                    } catch (Exception E) {
                        E.printStackTrace();
                    }
                }

            }
        });
        add(b1);

        JButton b2 = new JButton("Back");
        b2.setBackground(Color.WHITE);
        b2.setForeground(Color.BLACK);
        b2.setBounds(610,400,100,25);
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

    public static void main(String[] args) {
        new Deposit("");

    }
}
