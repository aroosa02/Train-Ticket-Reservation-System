package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Cancel extends JFrame implements ActionListener {

    JTextField txtPNR;
    JLabel labelCNIC, labelTrainID, labelTrainName, labelDate;
    JButton fetchTicket, cancelTicket;
    JLabel background;

    public Cancel() {

        setTitle("Cancel Ticket");
        setSize(600, 400);
        setLocation(400, 150);
        setLayout(null);

        // Background Image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(600, 400, Image.SCALE_SMOOTH);
        background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 600, 400);
        setContentPane(background);
        background.setLayout(null); // Important to allow absolute positioning

        // Heading
        JLabel heading = new JLabel("Cancel Ticket");
        heading.setBounds(200, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setForeground(Color.RED);
        background.add(heading);

        // PNR input
        JLabel lblPNR = new JLabel("Enter PNR:");
        lblPNR.setBounds(50, 80, 100, 25);
        background.add(lblPNR);

        txtPNR = new JTextField();
        txtPNR.setBounds(150, 80, 200, 25);
        background.add(txtPNR);

        fetchTicket = new JButton("Fetch Ticket");
        fetchTicket.setBounds(370, 80, 130, 25);
        fetchTicket.addActionListener(this);
        background.add(fetchTicket);

        // Labels for ticket info
        labelCNIC = new JLabel();
        labelTrainID = new JLabel();
        labelTrainName = new JLabel();
        labelDate = new JLabel();

        addLabel("CNIC:", 50, 130, labelCNIC);
        addLabel("Train ID:", 50, 170, labelTrainID);
        addLabel("Train Name:", 50, 210, labelTrainName);
        addLabel("Travel Date:", 50, 250, labelDate);

        // Cancel button
        cancelTicket = new JButton("Cancel Ticket");
        cancelTicket.setBounds(200, 300, 180, 30);
        cancelTicket.addActionListener(this);
        cancelTicket.setEnabled(false); // Only enabled after fetching
        background.add(cancelTicket);

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    // Method to add label + value
    public void addLabel(String text, int x, int y, JLabel valueLabel) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 100, 25);
        background.add(lbl);
        if (valueLabel != null) {
            valueLabel.setBounds(x + 120, y, 300, 25);
            background.add(valueLabel);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String pnr = txtPNR.getText().trim();

        if (ae.getSource() == fetchTicket) {
            try {
                ConnectionSQL c = new ConnectionSQL();
                ResultSet rs = c.s.executeQuery("SELECT * FROM reservation WHERE PNR='" + pnr + "'");
                if (rs.next()) {
                    labelCNIC.setText(rs.getString("CNIC"));
                    labelTrainID.setText(rs.getString("Train_ID"));
                    labelTrainName.setText(rs.getString("Train_Name"));
                    labelDate.setText(rs.getString("Date"));
                    cancelTicket.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No ticket found with that PNR.");
                    cancelTicket.setEnabled(false);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancelTicket) {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel this ticket?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                ConnectionSQL c = new ConnectionSQL();
                int deleted = c.s.executeUpdate("DELETE FROM reservation WHERE PNR='" + pnr + "'");
                if (deleted > 0) {
                    JOptionPane.showMessageDialog(null, "Ticket cancelled successfully.");
                    labelCNIC.setText("");
                    labelTrainID.setText("");
                    labelTrainName.setText("");
                    labelDate.setText("");
                    cancelTicket.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Cancellation failed. Try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Cancel();
    }
}
