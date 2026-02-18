package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Payment extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5;
    JTextField tf1, tf2, tf3, tf4;
    JComboBox<String> cb;
    JButton pay;

    public Payment() {
        setTitle("Payment Section");
        setSize(500, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(500, 350, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 500, 350);
        add(background);

        JLabel heading = new JLabel("Train Ticket Payment");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBounds(140, 10, 250, 30);
        background.add(heading);

        l1 = new JLabel("PNR:");
        l1.setBounds(50, 60, 100, 25);
        background.add(l1);
        tf1 = new JTextField();
        tf1.setBounds(150, 60, 250, 25);
        background.add(tf1);

        l2 = new JLabel("CNIC:");
        l2.setBounds(50, 100, 100, 25);
        background.add(l2);
        tf2 = new JTextField();
        tf2.setBounds(150, 100, 250, 25);
        background.add(tf2);

        l3 = new JLabel("Amount Paid:");
        l3.setBounds(50, 140, 100, 25);
        background.add(l3);
        tf3 = new JTextField();
        tf3.setBounds(150, 140, 250, 25);
        background.add(tf3);

        l4 = new JLabel("Date:");
        l4.setBounds(50, 180, 100, 25);
        background.add(l4);
        tf4 = new JTextField("2025-06-19");
        tf4.setBounds(150, 180, 250, 25);
        background.add(tf4);

        l5 = new JLabel("Method:");
        l5.setBounds(50, 220, 100, 25);
        background.add(l5);
        cb = new JComboBox<>(new String[]{"Cash", "Card", "Easypaisa", "JazzCash"});
        cb.setBounds(150, 220, 250, 25);
        background.add(cb);

        pay = new JButton("Pay");
        pay.setBounds(180, 260, 120, 30);
        pay.addActionListener(this);
        background.add(pay);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            String pnr = tf1.getText();
            String cnic = tf2.getText();
            String amount = tf3.getText();
            String date = tf4.getText();
            String method = (String) cb.getSelectedItem();

            if (pnr.equals("") || cnic.equals("") || amount.equals("") || date.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            try {
                ConnectionSQL c = new ConnectionSQL();
                String query = "INSERT INTO payment (PNR, CNIC, Amount_Paid, Payment_Date, Payment_Method) " +
                        "VALUES ('" + pnr + "', '" + cnic + "', '" + amount + "', '" + date + "', '" + method + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Payment Successful!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new Payment();
    }
}
