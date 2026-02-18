/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package train_management_system;

import java.sql.*; // Importing the SQL package to work with SQL databases


public class ConnectionSQL {

    // This class is used to establish a connection to the SQL database
    Connection c;
    Statement s;
  
    

    public ConnectionSQL(){
        // Constructor to establish a connection to the database
        try {
            // Load the JDBC driver // Register the JDBC driver
            // The driver is responsible for establishing a connection to the database
            Class.forName("com.mysql.cj.jdbc.Driver"); // com.mysql.cj.jdbc.Driver is the MySQL JDBC driver
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Train_Management_System4","root","1234567890");//connection string
            s = c.createStatement(); // Create a statement object to execute SQL queries

        } catch (Exception e) {
            // Handle exceptions related to database connection
            e.printStackTrace();
        }
    }
    


}
 