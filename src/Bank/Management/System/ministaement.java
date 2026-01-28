package Bank.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ministaement extends JFrame {
    String pin;

    JTable t1;
    ministaement(String pin){
        this.pin=pin;


        JLabel l1 = new JLabel();
        l1.setBounds(20, 70, 300, 20);
        l1.setFont(new Font("Tahoma",Font.BOLD,15));
        l1.setForeground(Color.BLACK);
        add(l1);

        t1 = new JTable();
        t1.setBounds(50,150,300,200);
        t1.setBackground(new Color(255,182,193));
        t1.setForeground(Color.BLACK);
        add(t1);

        JLabel l3 = new JLabel();
        l3.setBounds(20, 400, 300, 20);
        l3.setFont(new Font("Tahoma",Font.BOLD,15));
        l3.setForeground(Color.BLACK);
        add(l3);

        JButton b1 = new JButton("Exit");
        b1.setBounds(120,500,100,20);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.white);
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
            String q = "select * from login where pin = '"+pin+"'";
            ResultSet resultSet = c.statement.executeQuery(q);
            while (resultSet.next()){
                l1.setText("Card No:" +resultSet.getString("card_number").substring(0,4) +"XXXXXXXX"+ resultSet.getString("card_number").substring(12,16));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {

            conn c = new conn();
            String q1 = "select type,ammount from deposit where pin = '"+pin+"'";
            ResultSet resultSet = c.statement.executeQuery(q1);
            t1.setModel(DbUtils.resultSetToTableModel(resultSet));


        } catch (Exception e1) {
            e1.printStackTrace();
        }

        try {

            conn c = new conn();
            int balance = 0;
            ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
            while (resultSet.next()){
                if (resultSet.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(resultSet.getString("ammount"));
                }else{
                    balance -= Integer.parseInt(resultSet.getString("ammount"));
                }
            }
            l3.setText("Your Balance Rs. "+balance);

        } catch (Exception e2) {
            e2.printStackTrace();
        }

        setSize(500, 600);
        setLocation(400, 50);
        getContentPane().setBackground(new Color(255,182,193));
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {

        new ministaement("");

    }
}
