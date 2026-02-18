package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Train Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        BackgroundPanel backgroundPanel = new BackgroundPanel("/train_management_system/train.png");
        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);

        JLabel titleLabel = new JLabel("Train Management System", JLabel.CENTER);
        titleLabel.setFont(Theme.TITLE_FONT);
        titleLabel.setForeground(Theme.BUTTON_COLOR);
        backgroundPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton btnReservation = new JButton("Reservation");
        JButton btnSchedule = new JButton("Schedule");
        JButton btnExit = new JButton("Exit");

        styleButton(btnReservation);
        styleButton(btnSchedule);
        styleButton(btnExit);

        btnReservation.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Reservation Module Coming Soon!");
        });

        btnSchedule.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Schedule Module Coming Soon!");
        });

        btnExit.addActionListener(e -> System.exit(0));

        buttonPanel.add(btnReservation);
        buttonPanel.add(btnSchedule);
        buttonPanel.add(btnExit);

        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setBackground(Theme.BUTTON_COLOR);
        button.setForeground(Theme.BUTTON_TEXT_COLOR);
        button.setFont(Theme.MAIN_FONT);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu());
    }
}