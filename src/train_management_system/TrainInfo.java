/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package train_management_system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class TrainInfo extends JFrame {

    JTable trainTable, reservationTable;

    public TrainInfo() {
        setTitle("Train & Reservation Information");
        setSize(900, 700);
        setLocation(300, 100);
        setLayout(null);

        // Background image
        ImageIcon bg = new ImageIcon(ClassLoader.getSystemResource("train_management_system/train2.png"));
        Image img = bg.getImage().getScaledInstance(900, 700, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 900, 700);
        add(background);

        JLabel heading1 = new JLabel("Train Schedule");
        heading1.setFont(new Font("Tahoma", Font.BOLD, 20));
        heading1.setBounds(320, 10, 300, 30);
        background.add(heading1);

        trainTable = new JTable();
        JScrollPane jsp1 = new JScrollPane(trainTable);
        jsp1.setBounds(20, 50, 840, 250);
        background.add(jsp1);

        JLabel heading2 = new JLabel("Reservation Records");
        heading2.setFont(new Font("Tahoma", Font.BOLD, 20));
        heading2.setBounds(300, 320, 300, 30);
        background.add(heading2);

        reservationTable = new JTable();
        JScrollPane jsp2 = new JScrollPane(reservationTable);
        jsp2.setBounds(20, 360, 840, 270);
        background.add(jsp2);

        try {
            ConnectionSQL c = new ConnectionSQL();
            ResultSet rs1 = c.s.executeQuery("SELECT * FROM train");
            trainTable.setModel(DbUtils.resultSetToTableModel(rs1));

            ResultSet rs2 = c.s.executeQuery("SELECT * FROM reservation");
            reservationTable.setModel(DbUtils.resultSetToTableModel(rs2));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching data.");
        }

        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public static void main(String[] args) {
        new TrainInfo();
    }
}
