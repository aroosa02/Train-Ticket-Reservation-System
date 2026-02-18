/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JTextField tfUsername;
    JPasswordField pfPassword;
    JButton btnLogin;

    public Login() {
        setTitle("Login");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        // Background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 500, 400);
        add(background);

        JLabel heading = new JLabel("Admin Login");
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        heading.setBounds(150, 30, 250, 40);
        background.add(heading);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(100, 100, 100, 25);
        background.add(lblUser);

        tfUsername = new JTextField();
        tfUsername.setBounds(220, 100, 150, 25);
        background.add(tfUsername);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(100, 150, 100, 25);
        background.add(lblPass);

        pfPassword = new JPasswordField();
        pfPassword.setBounds(220, 150, 150, 25);
        background.add(pfPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(190, 220, 100, 30);
        background.add(btnLogin);
        btnLogin.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String user = tfUsername.getText();
        String pass = String.valueOf(pfPassword.getPassword());

        if (user.equals("aroosa") && pass.equals("admin123")) {
            new Home();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

