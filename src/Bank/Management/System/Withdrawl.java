package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Withdrawl extends JFrame {
    String pin;

    JTextField t1;
    Withdrawl(String pin){
        this.pin=pin;

        JLabel l1 = new JLabel("ENTER YOUR AMOUNT");
        l1.setBounds(400,190,400,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,13));
        add(l1);

        JLabel l2 = new JLabel("MAXIMUM WITHDRAWL IS RS 10,000");
        l2.setBounds(400,160,400,20);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Tahoma",Font.BOLD,13));
        add(l2);

        t1 = new JTextField();
        t1.setBounds(400,220,250,20);
        t1.setBackground(new Color(180,224,231));
        t1.setForeground(Color.BLACK);
        add(t1);

        JButton b1 = new JButton("Withdraw");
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
                        String q = "select * from deposit where pin = '"+pin+"'";
                        ResultSet resultSet = c.statement.executeQuery(q);
                        int balance = 0;
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")) {
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit values('Withdraw','"+pin+"','"+amount+"')");
                        JOptionPane.showMessageDialog(null,"Rs. "+amount+" Withdraw Successfully");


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

    static void main(String[] args) {
        new Withdrawl("");

    }

}
