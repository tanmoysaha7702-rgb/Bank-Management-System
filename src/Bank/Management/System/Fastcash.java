package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Fastcash extends JFrame {
    String pin;
    Fastcash(String pin){
        this.pin=pin;



        JLabel l1 = new JLabel("SELECT WITHDRAWL AMOUNT AMOUNT");
        l1.setBounds(400,190,400,20);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Tahoma",Font.BOLD,13));
        add(l1);

        JButton b1 = new JButton("Rs. 100");
        b1.setBounds(340,263,120,30);
        b1.setBackground(new Color(0,103,79));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    try {
                        conn c = new conn();
                        int withdrawAmount = 100;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")) {
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("INSERT INTO deposit (type, pin, ammount) VALUES ('Withdraw', '" + pin + "', '" + withdrawAmount + "')");
                        JOptionPane.showMessageDialog(null,"Success");

                    } catch (Exception E) {
                        E.printStackTrace();
                    }

                }

            }
        });
        add(b1);

        JButton b2 = new JButton("Rs. 1000");
        b2.setBounds(340,306,120,30);
        b2.setBackground(new Color(0,103,79));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b2){
                    try {

                        conn c = new conn();
                        int withdrawAmount = 1000;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")){
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit (type,pin,ammount) values ('withdarw','"+pin+"','"+withdrawAmount+"')");
                        JOptionPane.showMessageDialog(null,"Success");

                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            }
        });
        add(b2);

        JButton b3 = new JButton("Rs. 5000");
        b3.setBounds(340,350,120,30);
        b3.setBackground(new Color(0,103,79));
        b3.setForeground(Color.WHITE);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b3){
                    try {

                        conn c = new conn();
                        int withdrawAmount = 5000;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")){
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit (type,pin,ammount) values ('withdarw','"+pin+"','"+withdrawAmount+"')");
                        JOptionPane.showMessageDialog(null,"Success");


                    } catch (Exception ex2) {
                        ex2.printStackTrace();
                    }
                }

            }
        });
        add(b3);

        JButton b4 = new JButton("Rs. 500");
        b4.setBounds(555,263,160,30);
        b4.setBackground(new Color(0,103,79));
        b4.setForeground(Color.WHITE);
        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b4){
                    try {

                        conn c = new conn();
                        int withdrawAmount = 500;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")){
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit (type,pin,ammount) values ('withdarw','"+pin+"','"+withdrawAmount+"')");
                        JOptionPane.showMessageDialog(null,"Success");


                    } catch (Exception ex3) {
                        ex3.printStackTrace();
                    }
                }

            }
        });
        add(b4);

        JButton b5 = new JButton("Rs. 8000");
        b5.setBounds(555,306,160,30);
        b5.setBackground(new Color(0,103,79));
        b5.setForeground(Color.WHITE);
        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b5){
                    try {

                        conn c = new conn();
                        int withdrawAmount = 8000;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")){
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit (type,pin,ammount) values ('withdarw','"+pin+"','"+withdrawAmount+"')");
                        JOptionPane.showMessageDialog(null,"Success");


                    } catch (Exception ex4) {
                        ex4.printStackTrace();
                    }
                }

            }
        });
        add(b5);

        JButton b6 = new JButton("Rs. 10000");
        b6.setBounds(555,350,160,30);
        b6.setBackground(new Color(0,103,79));
        b6.setForeground(Color.WHITE);
        b6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b6){
                    try {
                        conn c = new conn();
                        int withdrawAmount = 10000;
                        int balance = 0;
                        ResultSet resultSet = c.statement.executeQuery("select * from deposit where pin = '"+pin+"'");
                        while (resultSet.next()){
                            if (resultSet.getString("type").equals("Deposit")){
                                balance += Integer.parseInt(resultSet.getString("ammount"));
                            }else {
                                balance -= Integer.parseInt(resultSet.getString("ammount"));
                            }
                        }
                        c.statement.executeUpdate("insert into deposit (type,pin,ammount) values ('withdarw','"+pin+"','"+withdrawAmount+"')");
                        JOptionPane.showMessageDialog(null,"Success");


                    } catch (Exception ex5) {
                        ex5.printStackTrace();
                    }

                }

            }
        });
        add(b6);

        JButton b7 = new JButton("Back");
        b7.setBounds(555,395,160,30);
        b7.setBackground(new Color(0,103,79));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b7){
                    new main2(pin);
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
        new Fastcash("");
    }
}
