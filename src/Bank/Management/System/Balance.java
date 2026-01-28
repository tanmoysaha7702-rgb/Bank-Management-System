package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Balance extends JFrame {
    String pin;
    JLabel l2;
    Balance(String pin){
        this.pin=pin;

        JLabel l1 = new JLabel("Your Current Account Balance is Rs");
        l1.setBounds(350,180,400,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l1);

        l2 = new JLabel();
        l2.setBounds(350,210,200,20);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Tahoma",Font.BOLD,15));
        add(l2);

        JButton b1 = new JButton("Back");
        b1.setBounds(555,395,160,30);
        b1.setBackground(new Color(0,103,79));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    new main2(pin);
                }

            }
        });
        add(b1);

        try {

            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
            int balance=0;
            while (resultSet.next()){
                if (resultSet.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(resultSet.getString("ammount"));
                }else {
                    balance -= Integer.parseInt(resultSet.getString("ammount"));
                }
            }
            l2.setText(""+balance);

        } catch (Exception E) {
            E.printStackTrace();
        }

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
        new Balance("");
    }
}
