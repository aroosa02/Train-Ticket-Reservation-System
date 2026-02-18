package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Journey_details extends JFrame implements ActionListener {

    JTextField txtPNR;
    JButton fetchDetails;

    JLabel labelPNR, labelTicketNo, labelCNIC, labelTrainID, labelTrainName;
    JLabel labelSource, labelDestination, labelDate, labelClass, labelPrice;
    JLabel labelArrival, labelDeparture;

    public Journey_details() {

        // Frame design
        setSize(850, 600);
        setLocation(300, 100);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Important

        // Background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(850, 600, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 850, 600);
        add(background);

        // Heading
        JLabel heading = new JLabel("Journey Details");
        heading.setBounds(300, 20, 400, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        heading.setForeground(Color.BLACK);
        background.add(heading);

        // PNR input field
        JLabel lblPNR = new JLabel("Enter PNR");
        lblPNR.setBounds(50, 90, 100, 25);
        background.add(lblPNR);

        txtPNR = new JTextField();
        txtPNR.setBounds(150, 90, 200, 25);
        background.add(txtPNR);

        fetchDetails = new JButton("Fetch Journey");
        fetchDetails.setBounds(370, 90, 150, 25);
        fetchDetails.addActionListener(this);
        background.add(fetchDetails);

        // Initialize label objects
        labelPNR = new JLabel();
        labelTicketNo = new JLabel();
        labelCNIC = new JLabel();
        labelTrainID = new JLabel();
        labelTrainName = new JLabel();
        labelSource = new JLabel();
        labelDestination = new JLabel();
        labelDate = new JLabel();
        labelClass = new JLabel();
        labelPrice = new JLabel();
        labelArrival = new JLabel();
        labelDeparture = new JLabel();

        // Journey details labels (row by row)
        addLabel("PNR", 50, 140, labelPNR, background);
        addLabel("Ticket No", 50, 180, labelTicketNo, background);
        addLabel("CNIC", 50, 220, labelCNIC, background);
        addLabel("Train ID", 50, 260, labelTrainID, background);
        addLabel("Train Name", 50, 300, labelTrainName, background);
        addLabel("Arrival Time", 50, 340, labelArrival, background);

        addLabel("Source", 400, 140, labelSource, background);
        addLabel("Destination", 400, 180, labelDestination, background);
        addLabel("Date", 400, 220, labelDate, background);
        addLabel("Class", 400, 260, labelClass, background);
        addLabel("Price", 400, 300, labelPrice, background);
        addLabel("Departure Time", 400, 340, labelDeparture, background);

        setVisible(true);
    }

    // helper method for adding label + value
    public void addLabel(String text, int x, int y, JLabel valueLabel, JLabel background) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 100, 25);
        background.add(lbl);
        if (valueLabel != null) {
            valueLabel.setBounds(x + 110, y, 200, 25);
            background.add(valueLabel);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == fetchDetails) {
            String pnr = txtPNR.getText();

            try {
                ConnectionSQL c = new ConnectionSQL();
                String query = "SELECT * FROM reservation WHERE PNR='" + pnr + "'";
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    // set label texts from DB values
                    labelPNR.setText(rs.getString("PNR"));
                    labelTicketNo.setText(rs.getString("Ticket_Number"));
                    labelCNIC.setText(rs.getString("CNIC"));
                    labelTrainID.setText(rs.getString("Train_ID"));
                    labelTrainName.setText(rs.getString("Train_Name"));
                    labelSource.setText(rs.getString("Source"));
                    labelDestination.setText(rs.getString("Destination"));
                    labelDate.setText(rs.getString("Date"));
                    labelClass.setText(rs.getString("Class"));
                    labelPrice.setText(rs.getString("Price"));
                    labelArrival.setText(rs.getString("Arrival_Time"));
                    labelDeparture.setText(rs.getString("Departure_Time"));

                } else {
                    JOptionPane.showMessageDialog(null, "No reservation found with this PNR");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Journey_details();
    }
}
