/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {

    JButton btnReserve, btnPayment, btnInfo, btnCustomer, btnJourney, btnCancel, btnLogout;

    public Home() {
        setTitle("Train Reservation Home");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        // Set background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train.png"));
        Image img = bg.getImage().getScaledInstance(900, 600, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 900, 600);
        add(background);

        
       JPanel headingPanel = new JPanel();
       headingPanel.setBounds(230, 20, 500, 50); 

       JLabel heading = new JLabel("TRAIN RESERVATION SYSTEM");
       heading.setFont(new Font("Arial", Font.BOLD, 30));
       heading.setForeground(Color.WHITE);
       headingPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
       headingPanel.setBackground(new Color(0, 0, 0, 150));

       headingPanel.add(heading);
       background.add(headingPanel);


        btnReserve = new JButton("Reserve Ticket");
        btnReserve.setFocusable(false);
        btnReserve.setBounds(350, 100, 200, 40);
        background.add(btnReserve);
        btnReserve.addActionListener(this);

        btnPayment = new JButton("Payment");
        btnPayment.setFocusable(false);
        btnPayment.setBounds(350, 160, 200, 40);
        background.add(btnPayment);
        btnPayment.addActionListener(this);

        btnInfo = new JButton("Train&Reservation Info");
        btnInfo.setBounds(350, 220, 200, 40);
        btnInfo.setFocusable(false);
        background.add(btnInfo);
        btnInfo.addActionListener(this);

        btnCustomer = new JButton("Add Passenger Info");
        btnCustomer.setBounds(350, 280, 200, 40);
        btnCustomer.setFocusable(false);
        background.add(btnCustomer);
        btnCustomer.addActionListener(this);

        btnJourney = new JButton("Journey Details");
        btnJourney.setBounds(350, 340, 200, 40);
        btnJourney.setFocusable(false);
        background.add(btnJourney);
        btnJourney.addActionListener(this);

        btnCancel = new JButton("Cancel Ticket");
        btnCancel.setBounds(350, 400, 200, 40);
        btnCancel.setFocusable(false);
        background.add(btnCancel);
        btnCancel.addActionListener(this);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(350, 460, 200, 40);
        btnLogout.setFocusable(false);
        background.add(btnLogout);
        btnLogout.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnReserve) {
            new ReserveTicket();
           
        } else if (e.getSource() == btnPayment) {
            new Payment();
            
        } else if (e.getSource() == btnInfo) {
            new TrainInfo();
            
        } else if (e.getSource() == btnCustomer) {
            new CustomerInfo();
          
        } else if (e.getSource() == btnJourney) {
            new Journey_details();
           
        } else if (e.getSource() == btnCancel) {
            new Cancel();
            
        } else if (e.getSource() == btnLogout) {
            System.exit(0);
            
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
