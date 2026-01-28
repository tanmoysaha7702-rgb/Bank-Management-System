package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame {
    JComboBox r1,r2,r3,r4,r5;

    JTextField t1,t2;

    JRadioButton c1,c2,c3,c4;

    Signup2(){

        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i.getImage().getScaledInstance(90,80,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(i2);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(20,20,90,80);
        add(label);

        JLabel l1 = new JLabel("Page 2 :-");
        l1.setBounds(200,20,150,50);
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("Tahoma",Font.BOLD,16));
        add(l1);

        JLabel l2 = new JLabel("Additonal Details");
        l2.setBounds(200,50,150,50);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Tahoma",Font.BOLD,16));
        add(l2);

        JLabel l3 = new JLabel("Religion:");
        l3.setBounds(70,100,150,50);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l3);

        r1 = new JComboBox(new String[]{"Hindu","Muslim","Christian","Sikh","Other"});
        r1.setBounds(200,115,200,20);
        r1.setBackground(new Color(242,214,47));
        r1.setForeground(Color.BLACK);
        add(r1);

        JLabel l4 = new JLabel("Category:");
        l4.setBounds(70,150,150,50);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l4);

        r2 = new JComboBox(new String[]{"Genaral","SC","ST","OBC","Other"});
        r2.setBounds(200,165,200,20);
        r2.setBackground(new Color(242,214,47));
        r2.setForeground(Color.BLACK);
        add(r2);

        JLabel l5 = new JLabel("Income:");
        l5.setBounds(70,200,150,50);
        l5.setForeground(Color.BLACK);
        l5.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l5);

        r3 = new JComboBox(new String[]{"Null","<1,50,000","<2,50,000","5,00,000","Upto 10,00,000","Above 10,00,000"});
        r3.setBounds(200,215,200,20);
        r3.setBackground(new Color(242,214,47));
        r3.setForeground(Color.BLACK);
        add(r3);

        JLabel l6 = new JLabel("Educational:");
        l6.setBounds(70,250,150,50);
        l6.setForeground(Color.BLACK);
        l6.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l6);

        r4 = new JComboBox(new String[]{"Non-Graduate","Graduate","Post-Graduate","Doctorate","Other"});
        r4.setBounds(200,265,200,20);
        r4.setBackground(new Color(242,214,47));
        r4.setForeground(Color.BLACK);
        add(r4);

        JLabel l7 = new JLabel("Occupation:");
        l7.setBounds(70,300,150,50);
        l7.setForeground(Color.BLACK);
        l7.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l7);

        r5 = new JComboBox(new String[]{"Salaried","Self-Employed","Business","Student","Retired","Other"});
        r5.setBounds(200,315,200,20);
        r5.setBackground(new Color(242,214,47));
        r5.setForeground(Color.BLACK);
        add(r5);

        JLabel l8 = new JLabel("PAN Number:");
        l8.setBounds(70,350,150,50);
        l8.setForeground(Color.BLACK);
        l8.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l8);

        t1 = new JTextField();
        t1.setBounds(200,365,200,20);
        t1.setBackground(Color.WHITE);
        t1.setForeground(Color.BLACK);
        add(t1);

        JLabel l9 = new JLabel("Aadhar Number:");
        l9.setBounds(70,400,150,50);
        l9.setForeground(Color.BLACK);
        l9.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l9);

        t2 = new JTextField();
        t2.setBounds(200,415,200,20);
        t2.setBackground(Color.WHITE);
        t2.setForeground(Color.BLACK);
        add(t2);

        JLabel l10 = new JLabel("Senior Citizen:");
        l10.setBounds(70,450,150,50);
        l10.setForeground(Color.BLACK);
        l10.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l10);

        c1 = new JRadioButton("Yes");
        c1.setBounds(200,465,100,20);
        c1.setBackground(new Color(242,214,47));
        c1.setForeground(Color.BLACK);
        add(c1);

        c2 = new JRadioButton("No");
        c2.setBounds(300,465,200,20);
        c2.setBackground(new Color(242,214,47));
        c2.setForeground(Color.BLACK);
        add(c2);


        JLabel l11 = new JLabel("Existing Account:");
        l11.setBounds(70,500,150,50);
        l11.setForeground(Color.BLACK);
        l11.setFont(new Font("Tahoma",Font.BOLD,14));
        add(l11);

        c3 = new JRadioButton("Yes");
        c3.setBounds(200,515,100,20);
        c3.setBackground(new Color(242,214,47));
        c3.setForeground(Color.BLACK);
        add(c3);

        c4 = new JRadioButton("No");
        c4.setBounds(300,515,200,20);
        c4.setBackground(new Color(242,214,47));
        c4.setForeground(Color.BLACK);
        add(c4);

        JButton b1 = new JButton("Next");
        b1.setBounds(600,550,100,20);
        b1.setForeground(Color.BLACK);
        b1.setBackground(Color.WHITE);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==b1){
                    try {
                        conn c = new conn();
                        String religion = (String) r1.getSelectedItem();
                        String category = (String) r2.getSelectedItem();
                        String income = (String) r3.getSelectedItem();
                        String educational = (String) r4.getSelectedItem();
                        String occupation = (String) r5.getSelectedItem();
                        String pan = t1.getText();
                        String aadhar = t2.getText();
                        String senior = null;
                        if (c1.isSelected()){
                            senior = "yes";
                        } else if (c2.isSelected()) {
                            senior = "no";

                        }
                        String account = null;
                        if (c3.isSelected()){
                            account = "yes";
                        } else if (c4.isSelected()) {
                            account = "no";

                        }

                        String q = "insert into signup2 values('"+religion+"','"+category+"','"+income+"','"+educational+"','"+occupation+"','"+pan+"','"+aadhar+"','"+senior+"','"+account+"')";
                        c.statement.executeUpdate(q);
                        new Signup3();
                        setVisible(false);

                    } catch (Exception E) {
                        E.printStackTrace();
                    }
                }

            }
        });
        add(b1);



        setSize(850,750);
        getContentPane().setBackground(new Color(242,214,47));
        setLocation(250,0);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Signup2();
    }
}
