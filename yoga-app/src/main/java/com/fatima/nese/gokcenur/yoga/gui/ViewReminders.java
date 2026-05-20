/**
 * @file ViewReminders.java
 * @brief Panel for viewing reminders
 * @author Fatima Nese Gokcenur
 * @version 1.0
 * @date 2024
 */

package com.fatima.nese.gokcenur.yoga.gui;

import javax.swing.*;
import java.awt.*;

/**
 * @class ViewReminders
 * @brief A panel that displays the user's reminders in a table format
 * 
 * This panel shows a table of reminders with their dates, times, and statuses.
 * It includes a back button for navigation.
 */
public class ViewReminders extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable remindersTable;
    private JButton backButton;

    /**
     * @brief Constructor for ViewReminders
     * 
     * Initializes the panel with a table for displaying reminders
     * and a back button. Sets up the layout and table columns.
     */
    public ViewReminders() {
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Reminder", "Date", "Time", "Status"};
        Object[][] data = {}; // Empty data for now
        try {
            // Eğer burada veri çekme işlemi olacaksa, try-catch ile sarmala
            // data = ...
        } catch (Exception e) {
            // WindowBuilder için hata bastır
        }
        remindersTable = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(remindersTable);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Back");
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * @brief Gets the reminders table
     * @return JTable The table component displaying reminders
     */
    public JTable getRemindersTable() {
        return remindersTable;
    }

    /**
     * @brief Gets the back button
     * @return JButton The back button component
     */
    public JButton getBackButton() {
        return backButton;
    }

    /**
     * @brief Main method for testing purposes
     * @param strings Command line arguments
     */
    public static void main(String[] strings) {
        // TODO Auto-generated method stub
    }
} 