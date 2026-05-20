/**
 * @file ViewReminders.java
 * @brief This file contains the ViewReminders class implementation.
 * @details The ViewReminders class provides functionality to view and display
 *          reminders from the database, showing their details including ID,
 *          associated user, message, date, and time.
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024-03-19
 */

package com.fatima.nese.gokcenur.yoga;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * @class ViewReminders
 * @brief A class for viewing and displaying reminders from the database.
 * @details This class connects to the SQLite database and retrieves reminder
 *          information, displaying it in a formatted way. It joins the reminders
 *          table with the users table to show the associated username for each reminder.
 */
public class ViewReminders {
    /**
     * @brief The main entry point for viewing reminders.
     * @details This method establishes a database connection, executes a query
     *          to retrieve reminders with associated user information, and
     *          displays the results in a formatted way.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            
            // Create database connection
            Connection conn = DriverManager.getConnection("jdbc:sqlite:yoga_app.db");
            
            // Prepare and execute SQL query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT r.*, u.username FROM reminders r JOIN users u ON r.user_id = u.id");
            
            // Print results
            System.out.println("\nReminders Table Contents:");
            System.out.println("------------------------");
            while (rs.next()) {
                System.out.println("ID: " + rs.getString("id"));
                System.out.println("User: " + rs.getString("username"));
                System.out.println("Message: " + rs.getString("message"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));
                System.out.println("------------------------");
            }
            
            // Close connection
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 