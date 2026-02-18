package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class ReserveTicket extends JFrame implements ActionListener {

    JLabel labelName, labelNationality, labelAddress, labelGender;
    JLabel labelTrainID, labelTrainName, labelPrice, labelArrival, labelDeparture;
    JTextField txtCNIC;
    Choice source, destination, trainClass;
    JDateChooser dcDate;
    JButton fetchUser, fetchTrain, bookTicket, backButton;

    public ReserveTicket() {
        setSize(1000, 750);
        setLocation(200, 50);
        setLayout(null);

        // Background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(1000, 750, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 1000, 750);
        add(background);

        JLabel heading = new JLabel("Book Train Ticket");
        heading.setBounds(350, 20, 400, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        heading.setForeground(Color.BLUE);
        background.add(heading);

        JLabel lblCNIC = new JLabel("CNIC");
        lblCNIC.setBounds(50, 80, 100, 25);
        background.add(lblCNIC);
        txtCNIC = new JTextField();
        txtCNIC.setBounds(150, 80, 150, 25);
        background.add(txtCNIC);

        fetchUser = new JButton("Fetch Passenger");
        fetchUser.setBounds(310, 80, 140, 25);
        fetchUser.addActionListener(this);
        background.add(fetchUser);

        labelName = new JLabel();
        labelNationality = new JLabel();
        labelAddress = new JLabel();
        labelGender = new JLabel();

        addLabel("Name", 50, 120, labelName, background);
        addLabel("Nationality", 50, 160, labelNationality, background);
        addLabel("Address", 50, 200, labelAddress, background);
        addLabel("Gender", 50, 240, labelGender, background);

        addLabel("Source", 450, 80, null, background);
        source = new Choice();
        source.setBounds(570, 80, 150, 25);
        background.add(source);

        addLabel("Destination", 450, 120, null, background);
        destination = new Choice();
        destination.setBounds(570, 120, 150, 25);
        background.add(destination);

        try {
            ConnectionSQL c = new ConnectionSQL();
            ResultSet rs = c.s.executeQuery("SELECT DISTINCT Source, Destination FROM train");
            while (rs.next()) {
                source.add(rs.getString("Source"));
                destination.add(rs.getString("Destination"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        fetchTrain = new JButton("Fetch Train");
        fetchTrain.setBounds(740, 100, 100, 25);
        fetchTrain.addActionListener(this);
        background.add(fetchTrain);

        labelTrainID = new JLabel();
        labelTrainName = new JLabel();
        labelPrice = new JLabel();
        labelArrival = new JLabel();
        labelDeparture = new JLabel();

        addLabel("Train ID", 450, 160, labelTrainID, background);
        addLabel("Train Name", 450, 200, labelTrainName, background);
        addLabel("Arrival Time", 450, 240, labelArrival, background);
        addLabel("Departure Time", 450, 280, labelDeparture, background);

        addLabel("Class", 450, 320, null, background);
        trainClass = new Choice();
        trainClass.add("Economy");
        trainClass.add("Business");
        trainClass.setBounds(570, 320, 150, 25);
        background.add(trainClass);

        addLabel("Date", 450, 360, null, background);
        dcDate = new JDateChooser();
        dcDate.setBounds(570, 360, 150, 25);
        background.add(dcDate);

        addLabel("Price", 450, 400, labelPrice, background);

        bookTicket = new JButton("Reserve Ticket");
        bookTicket.setBounds(400, 500, 200, 30);
        bookTicket.addActionListener(this);
        background.add(bookTicket);

        // Back button (added here)
        backButton = new JButton("Back");
        backButton.setBounds(20, 20, 80, 30);
        backButton.addActionListener(this);
        background.add(backButton);

        setVisible(true);
    }

    public void addLabel(String text, int x, int y, JLabel valueLabel, JLabel background) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 120, 25);
        background.add(lbl);
        if (valueLabel != null) {
            valueLabel.setBounds(x + 130, y, 250, 25);
            background.add(valueLabel);
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchUser) {
            String CNIC = txtCNIC.getText();
            try {
                ConnectionSQL c = new ConnectionSQL();
                ResultSet rs = c.s.executeQuery("SELECT * FROM passenger WHERE CNIC='" + CNIC + "'");
                if (rs.next()) {
                    labelName.setText(rs.getString("Name"));
                    labelAddress.setText(rs.getString("Nationality"));
                    labelGender.setText(rs.getString("Address"));
                    labelNationality.setText(rs.getString("Gender"));
                } else {
                    JOptionPane.showMessageDialog(null, "Passenger not found");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == fetchTrain) {
            String src = source.getSelectedItem();
            String dst = destination.getSelectedItem();
            
            if (src.equals(dst)){
                
                 JOptionPane.showMessageDialog(null, "SOURCE AND DESTINATION CAN NOT BE THE SAME");
            
            }
            
            try {
                ConnectionSQL c = new ConnectionSQL();
                ResultSet rs = c.s.executeQuery("SELECT * FROM train WHERE Source='" + src + "' AND Destination='" + dst + "'");
                if (rs.next()) {
                    labelTrainID.setText(rs.getString("Train_ID"));
                    labelTrainName.setText(rs.getString("Train_Name"));
                    labelArrival.setText(rs.getString("Arrival_Time"));
                    labelDeparture.setText(rs.getString("Departure_Time"));
                    Random rand = new Random();
                    int price = trainClass.getSelectedItem().equals("Economy") ? rand.nextInt(5000) + 8000 : rand.nextInt(8000) + 20000;
                    labelPrice.setText("Rs. " + price);
                } else {
                    JOptionPane.showMessageDialog(null, "No train found for selected route");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == bookTicket) {
            String CNIC = txtCNIC.getText();
            String trainID = labelTrainID.getText();
            String trainName = labelTrainName.getText();
            String src = source.getSelectedItem();
            String dst = destination.getSelectedItem();
            String arrival = labelArrival.getText();
            String departure = labelDeparture.getText();
            String cls = trainClass.getSelectedItem();
            String date = ((JTextField) dcDate.getDateEditor().getUiComponent()).getText();
            String price = labelPrice.getText();

            int confirm = JOptionPane.showConfirmDialog(null, "Confirm booking?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                ConnectionSQL c = new ConnectionSQL();
                Random random = new Random();
                String pnr = "PNR-" + random.nextInt(1000000);
                String ticket = "TIC-" + random.nextInt(10000);

                String query = "INSERT INTO reservation VALUES ('" + pnr + "', '" + ticket + "', '" + CNIC + "', '" + trainID + "', '" + trainName + "', '" + src + "', '" + dst + "', '" + date + "', '" + cls + "', '" + price + "', '" + arrival + "', '" + departure + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Ticket reserved successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == backButton) {
            new Home();   // Open Home window again
            dispose();    // Close current window
        }
    }

    public static void main(String[] args) {
        new ReserveTicket();
    }
}
