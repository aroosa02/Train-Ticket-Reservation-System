/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CustomerInfo extends JFrame implements ActionListener {

    JTextField tfCNIC, tfName, tfNationality, tfPhone, tfAddress, tfGender;
    JButton btnAdd, btnClear;
    JLabel background;

    public CustomerInfo() {
        setTitle("Passenger Information");
        setSize(500, 450);
        setLocation(400, 150);

        // Set background image first
        background = new JLabel(new ImageIcon("icons/train2.png"));
        setContentPane(background);
        background.setLayout(null);  // Allow absolute positioning on background

        JLabel lblHeading = new JLabel("Add Passenger Details");
        lblHeading.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeading.setBounds(140, 20, 250, 30);
        background.add(lblHeading);

        JLabel lblCNIC = new JLabel("CNIC:");
        lblCNIC.setBounds(50, 80, 120, 25);
        background.add(lblCNIC);

        tfCNIC = new JTextField();
        tfCNIC.setBounds(180, 80, 200, 25);
        background.add(tfCNIC);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 120, 120, 25);
        background.add(lblName);

        tfName = new JTextField();
        tfName.setBounds(180, 120, 200, 25);
        background.add(tfName);

        JLabel lblNationality = new JLabel("Nationality:");
        lblNationality.setBounds(50, 160, 120, 25);
        background.add(lblNationality);

        tfNationality = new JTextField();
        tfNationality.setBounds(180, 160, 200, 25);
        background.add(tfNationality);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(50, 200, 120, 25);
        background.add(lblPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(180, 200, 200, 25);
        background.add(tfPhone);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(50, 240, 120, 25);
        background.add(lblAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(180, 240, 200, 25);
        background.add(tfAddress);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(50, 280, 120, 25);
        background.add(lblGender);

        tfGender = new JTextField();
        tfGender.setBounds(180, 280, 200, 25);
        background.add(tfGender);

        btnAdd = new JButton("Add Passenger");
        btnAdd.setBounds(80, 340, 140, 30);
        btnAdd.addActionListener(this);
        background.add(btnAdd);

        btnClear = new JButton("Clear");
        btnClear.setBounds(250, 340, 140, 30);
        btnClear.addActionListener(this);
        background.add(btnClear);

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnAdd) {
            String cnic = tfCNIC.getText();
            String name = tfName.getText();
            String nationality = tfNationality.getText();
            String phone = tfPhone.getText();
            String address = tfAddress.getText();
            String gender = tfGender.getText();

            try {
                ConnectionSQL c = new ConnectionSQL();
                String query = "INSERT INTO passenger VALUES ('" + cnic + "', '" + name + "', '" + nationality + "', '" + phone + "', '" + address + "', '" + gender + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Passenger added successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to add passenger!");
            }
        } else if (ae.getSource() == btnClear) {
            tfCNIC.setText("");
            tfName.setText("");
            tfNationality.setText("");
            tfPhone.setText("");
            tfAddress.setText("");
            tfGender.setText("");
        }
    }

    public static void main(String[] args) {
        new CustomerInfo();
    }
}
